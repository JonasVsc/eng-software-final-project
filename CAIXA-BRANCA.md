# Fase 2 - Caixa Branca

## Cobertura antes

A suíte da fase 1 cobriu 181 de 183 instruções (98,9%) e 38 de 40 ramos (95%) de RegrasBiblioteca

![alt text](imgs/testes-cobertura-antes.png)

## Cobertura depois

- Em `multaTotalCentavos`, a lista `[0, 30, 30, 1]` para um aluno gera 10100 centavos antes da aplicação do teto. O teste percorre o ramo que reduz o total a 10000 centavos.
- Em `podeEmprestar`, um aluno com zero empréstimos ativos, multa de 1000 centavos e um atraso deve receber `false` por causa do atraso. Na expressão do código, a comparação `1000 < 1000` é falsa, então o Java avalia `!possuiAtraso`, que também é falso. Esse era o último ramo pendente. O caso está em [PodeEmprestarTest.java](kit-fase1/src/test/java/br/edu/biblioteca/PodeEmprestarTest.java), no teste `impedeEmprestimoComMultaNoLimiteEAtraso`.

![alt text](imgs/testes-corbetura-depois.png)

## Grafos de fluxo e caminhos independentes

### 1. Multa de um empréstimo — `multaCentavos`

```mermaid
flowchart TD
    A["A · Validar tipo e copiar diasAtraso para dias"] --> B{"B · Professor?"}
    B -->|Sim| C["C · dias = max(0, diasAtraso − 2)"]
    B -->|Não| D{"D · dias ≤ 11?"}
    C --> D
    D -->|Sim| E["E · multa = dias × 100"]
    D -->|Não| F["F · multa = 1000 + (dias − 10) × 200"]
    E --> G["G · Retornar multa"]
    F --> G
```

**V(G) = 3.**
- São 8 arestas e 7 nós (8 − 7 + 2 = 3)
- Dois predicados, B e D (2 + 1 = 3)
- Duas regiões internas mais a externa (2 + 1 = 3).

Os três casos são linhas de `calculaMultaSegundoCarenciaTarifaETeto` em [MultaCentavosTest.java](kit-fase1/src/test/java/br/edu/biblioteca/MultaCentavosTest.java).

| Caminho | Tipo e atraso | Esperado pelo Anexo A | Como percorre o código |
|---|---|---|---|
| A → B → D → E → G | ALUNO, 10 dias | 1000 centavos | Usa a primeira tarifa. |
| A → B → C → D → E → G | PROFESSOR, 3 dias | 0 centavos | Passa pelo ajuste de professor. O código desconta 2 dias e cobra 100 centavos no último dia de carência. |
| A → B → D → F → G | ALUNO, 29 dias | 4800 centavos | Usa a segunda tarifa: 1000 + 19 × 200. |

### 2. Renovação — `podeRenovar`

```mermaid
flowchart TD
    A["A · Validar tipo"] --> B{"B · Renovações feitas < 0?"}
    B -->|Sim| C["C · Lançar IllegalArgumentException"]
    B -->|Não| D{"D · Professor?"}
    D -->|Sim| E["E · máximo = 4"]
    D -->|Não| F["F · máximo = 2"]
    E --> G["G · Retornar se está abaixo do máximo, sem reserva e sem atraso"]
    F --> G
    C --> H["H · Saída"]
    G --> H
```

**V(G) = 3.**.
- São 9 arestas e 8 nós (9 − 8 + 2 = 3).
- Dois predicados, B e o ternário D (2 + 1 = 3).
- Duas regiões internas mais a externa (2 + 1 = 3).

Nos três casos, `possuiReserva` e `emAtraso` são `false`. Os métodos de teste estão em [PodeRenovarTest.java](kit-fase1/src/test/java/br/edu/biblioteca/PodeRenovarTest.java).

| Caminho | Tipo e renovações feitas | Esperado pelo Anexo A | Teste JUnit |
|---|---|---|---|
| A → B → C → H | ALUNO, −1 | `IllegalArgumentException` | `rejeitaQuantidadeNegativaDeRenovacoes` |
| A → B → D → F → G → H | ALUNO, 1 | `true` | `comparaQuantidadeDeRenovacoesComOLimite` |
| A → B → D → E → G → H | PROFESSOR, 3 | `false` | `comparaQuantidadeDeRenovacoesComOLimite` |


### 3. Soma das multas — `multaTotalCentavos`

```mermaid
flowchart TD
    A["A · Validar tipo"] --> B{"B · Lista nula?"}
    B -->|Sim| C["C · Lançar IllegalArgumentException"]
    B -->|Não| D["D · total = 0 e i = 1"]
    D --> E{"E · i < tamanho da lista?"}
    E -->|Sim| F["F · Somar a multa do índice i e incrementar i"]
    F --> E
    E -->|Não| G{"G · total > 10000?"}
    G -->|Sim| H["H · total = 10000"]
    G -->|Não| I["I · Retornar total"]
    H --> I
    I --> J["J · Saída"]
    C --> J
```

**V(G) = 4.**
- São 12 arestas e 10 nós (12 − 10 + 2 = 4)
- Três predicados, B, E e G (3 + 1 = 4)
- Três regiões internas mais a externa (3 + 1 = 4).

Todos os casos usam `ALUNO`. Os números da lista são dias de atraso de cada empréstimo. Os testes estão em [MultaTotalCentavosTest.java](kit-fase1/src/test/java/br/edu/biblioteca/MultaTotalCentavosTest.java).

| Caminho | Lista | Esperado pelo Anexo A | Teste JUnit |
|---|---|---|---|
| A → B → C → J | `null` | `IllegalArgumentException` | `rejeitaListaNula` |
| A → B → D → E → G → I → J | `[]` | 0 centavos | `somaMultasRespeitandoOTeto` |
| A → B → D → E → F → E → G → I → J | `[1, 2]` | 300 centavos | `somaMultasRespeitandoOTeto` |
| A → B → D → E → (F → E) × 3 → G → H → I → J | `[0, 30, 30, 1]` | 10000 centavos | `somaMultasRespeitandoOTeto` (caso acrescentado na fase 2) |
