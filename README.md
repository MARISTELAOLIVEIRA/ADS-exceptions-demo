# Demonstração de Tratamento de Exceções (Python e Java)

Projeto educacional que demonstra o tratamento de exceções em duas implementações de uma calculadora web: uma em Python (Flask) e outra em Java (Spring Boot + Thymeleaf).

## Conteúdo

- Código-fonte da calculadora em Flask: `python-web/`
- Código-fonte da calculadora em Spring Boot: `java-web/`

## Estrutura do projeto

```
ads-exceptions-demo/
├── python-web/   → Calculadora web em Python (Flask)
└── java-web/     → Calculadora web em Java (Spring Boot + Thymeleaf)
```

## Objetivo educacional

Demonstrar, de forma prática e comparativa, como Python e Java tratam exceções, reforçando boas práticas como logging, mensagens amigáveis ao usuário e separação entre erro técnico e mensagem de interface.

---

## Parte 1 — Python (Flask)

### Funcionalidades

- Interface web simples (HTML)
- Operações básicas: `+`, `-`, `*`, `/`
- Tratamento de exceções: `ValueError`, `ZeroDivisionError`
- Logging no backend

### Como executar

```bash
cd python-web
python3 -m venv venv        # (opcional)
source venv/bin/activate    # macOS / Linux
pip3 install -r requirements.txt
python3 app.py
# Acesse: http://127.0.0.1:5000
```

---

## Parte 2 — Java (Spring Boot)

### Funcionalidades

- Interface web com Thymeleaf
- Operações básicas: `+`, `-`, `*`, `/`
- Tratamento de exceções: `NumberFormatException`, `ArithmeticException`
- Uso de `try / catch / finally` onde aplicável
- Logging no backend

### Como executar

```bash
cd java-web
./mvnw spring-boot:run   # ou: mvn spring-boot:run
# Acesse: http://localhost:8080
```

---

## Exemplos para demonstração

- `10 / 2`  → operação válida
- `10 / 0`  → divisão por zero (erro tratado)
- `abc / 2` → entrada inválida (erro tratado)

## Conceitos demonstrados

- Tratamento de exceções em Python (`try / except`)
- Tratamento de exceções em Java (`try / catch / finally`)
- Logging e registro de erros
- Mensagens amigáveis ao usuário
- Comparação de abordagens entre linguagens

---

## Contexto acadêmico

Material de apoio para microaula teórico-prática (aprox. 30 minutos)

## Referências

- DEITEL, Paul; DEITEL, Harvey. Java: Como Programar. Pearson.
- LUTZ, Mark. Learning Python. O’Reilly Media.
- ORACLE. Java Documentation – Exceptions.
- PYTHON SOFTWARE FOUNDATION. Errors and Exceptions.

---
