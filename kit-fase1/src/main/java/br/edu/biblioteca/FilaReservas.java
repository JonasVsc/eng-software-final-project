package br.edu.biblioteca;

import java.util.LinkedList;
import java.util.Optional;

public class FilaReservas {

    private static final int CAPACIDADE = 5;

    private final LinkedList<String> alunos = new LinkedList<>();
    private final LinkedList<String> professores = new LinkedList<>();

    public void reservar(String usuario, TipoUsuario tipo) {
        validarUsuario(usuario);
        if (tipo == null) {
            throw new IllegalArgumentException("Informe o tipo de usuário.");
        }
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
        validarUsuario(usuario);
        return professores.remove(usuario) || alunos.remove(usuario);
    }

    public int posicao(String usuario) {
        validarUsuario(usuario);
        int indiceProfessor = professores.indexOf(usuario);
        if (indiceProfessor >= 0) {
            return indiceProfessor + 1;
        }
        int indiceAluno = alunos.indexOf(usuario);
        return indiceAluno < 0 ? 0 : professores.size() + indiceAluno + 1;
    }

    private static void validarUsuario(String usuario) {
        if (usuario == null || usuario.isBlank()) {
            throw new IllegalArgumentException("Informe o usuário.");
        }
    }

    public int tamanho() {
        return professores.size() + alunos.size();
    }

    public Optional<String> proximo() {
        return Optional.ofNullable(professores.isEmpty() ? alunos.pollFirst() : professores.pollFirst());
    }
}
