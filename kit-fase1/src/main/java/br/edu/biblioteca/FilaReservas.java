package br.edu.biblioteca;

import java.util.LinkedList;
import java.util.Optional;

public class FilaReservas {

    private static final int CAPACIDADE = 5;

    private final LinkedList<String> alunos = new LinkedList<>();

    private final LinkedList<String> professores = new LinkedList<>();

    public void reservar(String usuario, TipoUsuario tipo) {
        if (tipo == TipoUsuario.VISITANTE) {
            throw new IllegalStateException("Visitante não pode reservar.");
        }
        if (professores.contains(usuario) || alunos.contains(usuario)) {
            throw new IllegalStateException("Usuário já está na fila.");
        }
        if (tamanho() >= CAPACIDADE) {
            throw new IllegalStateException("Fila de reservas cheia.");
        }
        if (tipo == TipoUsuario.PROFESSOR) {
            professores.addLast(usuario);
        } else {
            alunos.addLast(usuario);
        }
    }

    public boolean cancelar(String usuario) {
        return professores.remove(usuario) || alunos.remove(usuario);
    }

    public int posicao(String usuario) {
        return 0;
    }

    public int tamanho() {
        return professores.size() + alunos.size();
    }

    public Optional<String> proximo() {
        return Optional.ofNullable(professores.isEmpty() ? alunos.pollFirst() : professores.pollFirst());
    }
}
