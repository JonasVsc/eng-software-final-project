# Testes de software do sistema de biblioteca

Projeto acadêmico de Engenharia de Software com testes de caixa-preta, testes de caixa-branca e desenvolvimento orientado por testes (TDD) de uma fila de reservas.

## Fase 1 · Testes de caixa-preta

A suíte exercita os sete métodos especificados no Anexo A. Os casos foram definidos por partição de equivalência e análise de valor-limite e executados contra o JAR fornecido pelo professor. Os testes usam JUnit 5 e ficam no pacote `br.edu.biblioteca`. [Código dos testes](kit-fase1/src/test/java/br/edu/biblioteca/)

## Fase 2 · Testes de caixa-branca

A equipe analisou o fluxo de controle de três métodos de `RegrasBiblioteca` e acrescentou dois casos de teste. Um deles revelou um defeito adicional. [Análise de cobertura e caminhos independentes](CAIXA-BRANCA.md)

## Fase 3 · Desenvolvimento orientado por testes

A classe `FilaReservas` atende professores antes dos alunos e preserva a ordem de chegada dentro de cada grupo. Os testes verificam as regras R1 a R8 e as entradas inválidas. O histórico Git registra os ciclos de TDD com os prefixos `[red]`, `[green]` e `[refactor]`. [Plano TDD](PLANO-TDD.md) · [Implementação](kit-fase1/src/main/java/br/edu/biblioteca/FilaReservas.java) · [Testes da fila](kit-fase1/src/test/java/br/edu/biblioteca/FilaReservasTest.java)

## Como executar

Com o JDK 17 ou superior e o Maven disponíveis no terminal, execute o comando abaixo na raiz do repositório.

```sh
mvn -f kit-fase1/pom.xml test
```

Para executar apenas os testes da fila de reservas, use o comando abaixo.

```sh
mvn -f kit-fase1/pom.xml -Dtest=FilaReservasTest test
```

Na verificação da fase 3, os 25 casos da fila passaram. A suíte completa executou 190 casos e reproduziu as 71 falhas de asserção registradas na fase 2. O Maven pode exibir `BUILD SUCCESS` mesmo com falhas. Confira o resumo dos testes em `kit-fase1/target/surefire-reports/` e o relatório de cobertura em `kit-fase1/target/site/jacoco/index.html`.

## Documentação

| Arquivo | Conteúdo |
| --- | --- |
| [PLANO-DE-TESTES.md](PLANO-DE-TESTES.md) | Classes de equivalência, valores-limite e casos JUnit que os exercitam. |
| [DEFEITOS.md](DEFEITOS.md) | Falhas observadas, com entradas e resultados esperados e obtidos. |
| [USO-DE-IA.md](USO-DE-IA.md) | Uso de IA nas fases 1 e 3, com os pedidos, o que foi aproveitado e os ajustes feitos. |
