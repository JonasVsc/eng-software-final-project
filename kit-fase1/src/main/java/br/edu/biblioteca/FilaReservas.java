package br.edu.biblioteca;

import java.util.LinkedList;
import java.util.Optional;

public class FilaReservas {

    private final LinkedList<String> alunos = new LinkedList<>();

    public void reservar(String usuario, TipoUsuario tipo) {
        alunos.addLast(usuario);
    }

    public int tamanho() {
        return alunos.size();
    }

    public Optional<String> proximo() {
        return Optional.ofNullable(alunos.pollFirst());
    }
}
