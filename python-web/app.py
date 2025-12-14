from flask import Flask, render_template, request
import logging

app = Flask(__name__)

# Logging simples para a demo (vai aparecer no terminal)
logging.basicConfig(
    level=logging.INFO,
    format="%(asctime)s | %(levelname)s | %(message)s"
)

@app.route("/", methods=["GET", "POST"])
def index():
    result = None
    error = None
    a = ""
    b = ""
    op = "divide"

    if request.method == "POST":
        a = request.form.get("a", "").strip()
        b = request.form.get("b", "").strip()
        op = request.form.get("op", "divide")

        try:
            # Pode gerar ValueError
            x = float(a)
            y = float(b)

            # Exemplo clássico para forçar exceção
            if op == "divide":
                # ZeroDivisionError acontece com int; com float vira inf em alguns casos,
                # então garantimos a regra didática:
                if y == 0:
                    raise ZeroDivisionError("Divisão por zero não é permitida.")
                result = x / y
            elif op == "add":
                result = x + y
            elif op == "subtract":
                result = x - y
            elif op == "multiply":
                result = x * y
            else:
                error = "Operação inválida."
                logging.warning("Operação inválida recebida: %s", op)

            logging.info("Operação=%s | a=%s | b=%s | result=%s", op, a, b, result)

        except ValueError as e:
            error = "Entrada inválida. Digite apenas números."
            logging.error("ValueError (conversão): a=%r b=%r | %s", a, b, e)

        except ZeroDivisionError as e:
            error = "Erro: não é possível dividir por zero."
            logging.error("ZeroDivisionError: a=%r b=%r | %s", a, b, e)

        except Exception:
            error = "Ocorreu um erro inesperado."
            logging.exception("Erro inesperado")

    return render_template("index.html", result=result, error=error, a=a, b=b, op=op)

if __name__ == "__main__":
    app.run(debug=True)
