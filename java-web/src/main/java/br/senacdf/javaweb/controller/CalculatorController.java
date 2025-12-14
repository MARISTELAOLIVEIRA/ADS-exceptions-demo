package br.senacdf.javaweb.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class CalculatorController {

    private static final Logger log = LoggerFactory.getLogger(CalculatorController.class);

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("a", "");
        model.addAttribute("b", "");
        model.addAttribute("op", "divide");
        model.addAttribute("result", null);
        model.addAttribute("error", null);
        return "index";
    }

    @PostMapping("/calc")
    public String calc(
            @RequestParam String a,
            @RequestParam String b,
            @RequestParam String op,
            Model model
    ) {
        String error = null;
        Double result = null;

        try {
            double x = Double.parseDouble(a.trim()); // pode gerar NumberFormatException
            double y = Double.parseDouble(b.trim());

            switch (op) {
                case "add" -> result = x + y;
                case "subtract" -> result = x - y;
                case "multiply" -> result = x * y;
                case "divide" -> {
                    // Forçando o exemplo didático:
                    if (y == 0) throw new ArithmeticException("Divisão por zero");
                    result = x / y;
                }
                default -> {
                    error = "Operação inválida.";
                    log.warn("Operação inválida recebida: {}", op);
                }
            }

            log.info("Operação={} | a={} | b={} | result={}", op, a, b, result);

        } catch (NumberFormatException e) {
            error = "Entrada inválida. Digite apenas números.";
            log.error("NumberFormatException: a='{}' b='{}' | {}", a, b, e.getMessage());

        } catch (ArithmeticException e) {
            error = "Erro: não é possível dividir por zero.";
            log.error("ArithmeticException: a='{}' b='{}' | {}", a, b, e.getMessage());

        } catch (Exception e) {
            error = "Ocorreu um erro inesperado.";
            log.error("Erro inesperado", e);

        } finally {
            // Para evidenciar o finally na microaula
            log.debug("Finally executado (op='{}')", op);
        }

        model.addAttribute("a", a);
        model.addAttribute("b", b);
        model.addAttribute("op", op);
        model.addAttribute("result", result);
        model.addAttribute("error", error);

        return "index";
    }
}
