package br.edu.biblioteca;

import static br.edu.biblioteca.TipoUsuario.ALUNO;
import static br.edu.biblioteca.TipoUsuario.PROFESSOR;
import static br.edu.biblioteca.TipoUsuario.VISITANTE;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

class FilaReservasTest {

    private final FilaReservas fila = new FilaReservas();

    @Test
    void filaNovaTemTamanhoZero() {
        assertEquals(0, fila.tamanho());
    }

    @Test
    void proximoEmFilaVazia() {
        assertEquals(Optional.empty(), fila.proximo());
    }

    @Test
    void alunosSaemNaOrdemDeChegada() {
        fila.reservar("Bia", ALUNO);
        fila.reservar("Ana", ALUNO);

        assertEquals(Optional.of("Bia"), fila.proximo());
        assertEquals(1, fila.tamanho());
        assertEquals(Optional.of("Ana"), fila.proximo());
        assertEquals(0, fila.tamanho());
    }

    @Test
    void professoresSaemAntesDosAlunos() {
        fila.reservar("Bia", ALUNO);
        fila.reservar("Rui", PROFESSOR);
        fila.reservar("Ana", ALUNO);
        fila.reservar("Eva", PROFESSOR);

        for (String usuario : List.of("Rui", "Eva", "Bia", "Ana")) {
            assertEquals(Optional.of(usuario), fila.proximo());
        }
    }

    @Test
    void rejeitaVisitante() {
        assertThrows(IllegalStateException.class, () -> fila.reservar("Leo", VISITANTE));
        assertEquals(0, fila.tamanho());
    }

    @ParameterizedTest
    @EnumSource(value = TipoUsuario.class, names = { "ALUNO", "PROFESSOR" })
    void rejeitaUsuarioJaNaFila(TipoUsuario tipo) {
        fila.reservar("Bia", ALUNO);

        assertThrows(IllegalStateException.class, () -> fila.reservar("Bia", tipo));
        assertEquals(1, fila.tamanho());
        assertEquals(Optional.of("Bia"), fila.proximo());
    }

    @Test
    void aceitaAQuintaReserva() {
        for (String usuario : List.of("Ana", "Bia", "Caio", "Davi")) {
            fila.reservar(usuario, ALUNO);
        }
        assertEquals(4, fila.tamanho());

        fila.reservar("Eva", PROFESSOR);
        assertEquals(5, fila.tamanho());
    }

    @ParameterizedTest
    @EnumSource(TipoUsuario.class)
    void rejeitaASextaReserva(TipoUsuario tipo) {
        for (String usuario : List.of("Ana", "Bia", "Caio", "Davi", "Eva")) {
            fila.reservar(usuario, ALUNO);
        }

        assertThrows(IllegalStateException.class, () -> fila.reservar("Rui", tipo));
        assertEquals(5, fila.tamanho());
    }

    @Test
    void cancelaUsuarioPresente() {
        fila.reservar("Ana", ALUNO);
        fila.reservar("Bia", ALUNO);
        fila.reservar("Caio", ALUNO);

        assertTrue(fila.cancelar("Bia"));
        assertEquals(2, fila.tamanho());
        assertEquals(Optional.of("Ana"), fila.proximo());
        assertEquals(Optional.of("Caio"), fila.proximo());
    }

    @Test
    void cancelarUsuarioAusenteDevolveFalse() {
        fila.reservar("Ana", ALUNO);

        assertFalse(fila.cancelar("Bia"));
        assertEquals(Optional.of("Ana"), fila.proximo());
    }

    @Test
    void posicaoDeUsuarioAusente() {
        assertEquals(0, fila.posicao("Ana"));
    }

    @Test
    void posicaoAcompanhaAOrdemDaFila() {
        fila.reservar("Ana", ALUNO);
        fila.reservar("Bia", ALUNO);
        fila.reservar("Rui", PROFESSOR);

        assertEquals(1, fila.posicao("Rui"));
        assertEquals(2, fila.posicao("Ana"));
        assertEquals(3, fila.posicao("Bia"));

        assertTrue(fila.cancelar("Ana"));
        assertEquals(0, fila.posicao("Ana"));
        assertEquals(2, fila.posicao("Bia"));

        assertEquals(Optional.of("Rui"), fila.proximo());
        assertEquals(0, fila.posicao("Rui"));
        assertEquals(1, fila.posicao("Bia"));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = "   ")
    void reservarRejeitaUsuarioInvalido(String usuario) {
        assertThrows(IllegalArgumentException.class, () -> fila.reservar(usuario, ALUNO));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = "   ")
    void cancelarRejeitaUsuarioInvalido(String usuario) {
        assertThrows(IllegalArgumentException.class, () -> fila.cancelar(usuario));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = "   ")
    void posicaoRejeitaUsuarioInvalido(String usuario) {
        assertThrows(IllegalArgumentException.class, () -> fila.posicao(usuario));
    }

    @Test
    void reservarRejeitaTipoNulo() {
        assertThrows(IllegalArgumentException.class, () -> fila.reservar("Ana", null));
    }
}
