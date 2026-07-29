# Exercício 5 — Menu de operações

## Objetivo

Praticar `switch`.

## TODO

- Criar método `calculate(double a, double b, int option)`.
- A opção `1` deve somar.
- A opção `2` deve subtrair.
- A opção `3` deve multiplicar.
- A opção `4` deve dividir.
- Usar obrigatoriamente `switch`.
- Lançar `IllegalArgumentException` para opção inválida.
- Desafio extra: impedir divisão por zero, lançando `ArithmeticException`.

## Critérios avaliados pelos testes

- Todas as operações são testadas.
- Opção inválida lança `IllegalArgumentException`.
- Divisão por zero lança `ArithmeticException`.
- O código usa `switch`.

## Como testar localmente

```bash
mvn test
```

## Como usar no GitHub

1. Criar repositório template com este conteúdo.
2. O formando cria um repositório a partir do template.
3. O formando resolve os `TODOs`.
4. O formando faz commit/push.
5. O GitHub Actions executa `mvn test`.
