# Plano TDD Fila Reservas

Cada função `bool test_...()` representa um teste planejado para `FilaReservasTest.java`. A ordem abaixo permite escrever um teste por vez e começar cada ciclo TDD pela falha esperada.

## R1 — Fila nova

Verificar o tamanho inicial e a consulta à fila vazia.

```
bool test_filaNovaTemTamanhoZero()
{
    fila = new FilaReservas()
    assert(fila.tamanho() == 0)
}

bool test_proximoEmFilaVazia()
{
    fila = new FilaReservas()
    assert(fila.proximo() == Optional.empty())
}
```

## R2 — Ordem de chegada dos alunos

Depois de atender um aluno, a próxima chamada deve atender o seguinte.

```
bool test_alunosSaemNaOrdemDeChegada()
{
    fila = new FilaReservas()
    fila.reservar("Bia", ALUNO)
    fila.reservar("Ana", ALUNO)

    assert(fila.proximo() == Optional.of("Bia"))
    assert(fila.tamanho() == 1)
    assert(fila.proximo() == Optional.of("Ana"))
    assert(fila.tamanho() == 0)
}
```

## R3 — Prioridade dos professores

Intercalar reservas dos dois tipos para verificar a prioridade e a ordem de chegada dentro de cada grupo.

```
bool test_professoresSaemAntesDosAlunos()
{
    fila = new FilaReservas()
    fila.reservar("Bia", ALUNO)
    fila.reservar("Rui", PROFESSOR)
    fila.reservar("Ana", ALUNO)
    fila.reservar("Eva", PROFESSOR)

    // Rui chegou antes de Eva. Bia chegou antes de Ana.
    for(usuario : ["Rui", "Eva", "Bia", "Ana"])
        assert(fila.proximo() == Optional.of(usuario))
}
```

## R4 — Reserva de visitante

Um visitante não pode reservar, mesmo com vaga disponível.

```
bool test_rejeitaVisitante()
{
    fila = new FilaReservas()
    assertThrows(IllegalStateException, fila.reservar("Leo", VISITANTE))
    assert(fila.tamanho() == 0)
}
```

## R5 — Reserva duplicada

A duplicidade depende do usuário que já está na fila, inclusive quando a segunda reserva informa outro tipo.

```
bool test_rejeitaUsuarioJaNaFila()
{
    fila = new FilaReservas()
    fila.reservar("Bia", ALUNO)

    for(tipo : [ALUNO, PROFESSOR])
        assertThrows(IllegalStateException, fila.reservar("Bia", tipo))

    assert(fila.tamanho() == 1)
    assert(fila.proximo() == Optional.of("Bia"))
}
```

## R6 — Capacidade da fila

Valores-limite: 4 reservas, 5 reservas e tentativa de inserir a 6ª.

```
bool test_aceitaAQuintaReserva()
{
    fila = new FilaReservas()
    for(usuario : ["Ana", "Bia", "Caio", "Davi"])
        fila.reservar(usuario, ALUNO)

    assert(fila.tamanho() == 4)
    fila.reservar("Eva", PROFESSOR)
    assert(fila.tamanho() == 5)
}

bool test_rejeitaASextaReserva()
{
    fila = new FilaReservas()
    for(usuario : ["Ana", "Bia", "Caio", "Davi", "Eva"])
        fila.reservar(usuario, ALUNO)

    for(tipo : [ALUNO, PROFESSOR, VISITANTE])
    {
        assertThrows(IllegalStateException, fila.reservar("Rui", tipo))
        assert(fila.tamanho() == 5)
    }
}
```

## R7 — Cancelamento

Classes de equivalência: usuário presente e usuário ausente.

```
bool test_cancelaUsuarioPresente()
{
    fila = new FilaReservas()
    fila.reservar("Ana", ALUNO)
    fila.reservar("Bia", ALUNO)
    fila.reservar("Caio", ALUNO)

    assert(fila.cancelar("Bia") == true)
    assert(fila.tamanho() == 2)
    assert(fila.proximo() == Optional.of("Ana"))
    assert(fila.proximo() == Optional.of("Caio"))
}

bool test_cancelarUsuarioAusenteDevolveFalse()
{
    fila = new FilaReservas()
    fila.reservar("Ana", ALUNO)
    assert(fila.cancelar("Bia") == false)
    assert(fila.proximo() == Optional.of("Ana"))
}
```

## R8 — Posição do usuário

A posição começa em 1, acompanha a ordem atual da fila e vale 0 para quem está ausente.

```
bool test_posicaoDeUsuarioAusente()
{
    fila = new FilaReservas()
    assert(fila.posicao("Ana") == 0)
}

bool test_posicaoAcompanhaAOrdemDaFila()
{
    fila = new FilaReservas()
    fila.reservar("Ana", ALUNO)
    fila.reservar("Bia", ALUNO)
    fila.reservar("Rui", PROFESSOR)

    assert(fila.posicao("Rui") == 1)
    assert(fila.posicao("Ana") == 2)
    assert(fila.posicao("Bia") == 3)

    assert(fila.cancelar("Ana") == true)
    assert(fila.posicao("Ana") == 0)
    assert(fila.posicao("Bia") == 2)

    assert(fila.proximo() == Optional.of("Rui"))
    assert(fila.posicao("Rui") == 0)
    assert(fila.posicao("Bia") == 1)
}
```

## Entradas inválidas

Classes inválidas: usuário nulo, vazio ou em branco nos três métodos que recebem usuário, e tipo nulo em `reservar()`.

```
bool test_reservarRejeitaUsuarioInvalido()
{
    fila = new FilaReservas()
    for(usuario : [null, "", "   "])
        assertThrows(IllegalArgumentException, fila.reservar(usuario, ALUNO))
}

bool test_cancelarRejeitaUsuarioInvalido()
{
    fila = new FilaReservas()
    for(usuario : [null, "", "   "])
        assertThrows(IllegalArgumentException, fila.cancelar(usuario))
}

bool test_posicaoRejeitaUsuarioInvalido()
{
    fila = new FilaReservas()
    for(usuario : [null, "", "   "])
        assertThrows(IllegalArgumentException, fila.posicao(usuario))
}

bool test_reservarRejeitaTipoNulo()
{
    fila = new FilaReservas()
    assertThrows(IllegalArgumentException, fila.reservar("Ana", null))
}
```

