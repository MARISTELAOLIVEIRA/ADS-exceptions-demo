Demonstração de Tratamento de Exceções
Python (Flask) e Java (Spring Boot)

Este projeto foi desenvolvido para fins educacionais, com o objetivo de demonstrar o tratamento de exceções em Python e Java, utilizando um exemplo visual e intuitivo: uma calculadora web.

A aplicação permite forçar erros clássicos, como divisão por zero e entrada inválida, evidenciando:

o uso de try/except em Python

o uso de try/catch/finally em Java

o registro de erros por meio de logging

a exibição de mensagens amigáveis ao usuário

Objetivo Educacional

Demonstrar, de forma prática e comparativa, como Python e Java tratam exceções durante a execução de um software, reforçando boas práticas de desenvolvimento e a importância do controle de falhas em sistemas reais.

Estrutura do Projeto

ads-exceptions-demo/
├── python-web/   → Calculadora web em Python (Flask)
└── java-web/     → Calculadora web em Java (Spring Boot + Thymeleaf)

Cada aplicação possui:

Interface web simples (HTML)

Tratamento explícito de exceções

Logging no backend

Mensagens claras para o usuário final

Parte 1 – Python (Flask)
Funcionalidades

Interface web de calculadora

Operações básicas (+, −, ×, ÷)

Tratamento de exceções:

Entrada inválida (ValueError)

Divisão por zero (ZeroDivisionError)

Logging no terminal

Como executar

cd python-web
pip3 install -r requirements.txt
python3 app.py
http://127.0.0.1:5000

Parte 2 – Java (Spring Boot)
Funcionalidades

Interface web de calculadora

Operações básicas (+, −, ×, ÷)

Tratamento de exceções:

Entrada inválida (NumberFormatException)

Divisão por zero (ArithmeticException)

Uso de try / catch / finally

Logging no backend

Como executar
cd java-web
mvn spring-boot:run
http://localhost:8080

Exemplos para demonstração

10 ÷ 2 → operação válida

10 ÷ 0 → erro tratado (divisão por zero)

abc ÷ 2 → erro tratado (entrada inválida)

Conceitos Demonstrados

Tratamento de exceções em Python (try / except)

Tratamento de exceções em Java (try / catch / finally)

Logging como boa prática de desenvolvimento

Mensagens amigáveis ao usuário

Separação entre erro técnico e mensagem de interface

Comparação entre linguagens diferentes para o mesmo problema

Contexto Acadêmico

Este projeto foi desenvolvido como apoio a uma microaula teórico-prática de 30 minutos, no contexto do Processo Seletivo para Professor de Análise e Desenvolvimento de Sistemas, demonstrando conceitos fundamentais de tratamento de exceções de forma clara, visual e didática.

Referências

DEITEL, Paul; DEITEL, Harvey. Java: Como Programar. Pearson.

LUTZ, Mark. Learning Python. O’Reilly Media.

ORACLE. Java Documentation – Exceptions.

PYTHON SOFTWARE FOUNDATION. Errors and Exceptions.