package biblioteca;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private List<Livro> livros;
    private List<Usuario> usuarios;
    private List<Emprestimo> emprestimos;

    public Biblioteca() {
        livros = new ArrayList<>();
        usuarios = new ArrayList<>();
        emprestimos = new ArrayList<>();
    }

    public void cadastrarLivro(Livro livro) {
        livros.add(livro);
    }

    public void cadastrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public Emprestimo registrarEmprestimo(int identificador, Livro livro, Usuario usuario,
            LocalDate dataEmprestimo, LocalDate dataPrevistaDevolucao) {
        if (!livros.contains(livro)) {
            throw new IllegalArgumentException("O livro não está cadastrado.");
        }

        if (!usuarios.contains(usuario)) {
            throw new IllegalArgumentException("O usuário não está cadastrado.");
        }

        for (Emprestimo emprestimo : emprestimos) {
            if (emprestimo.getLivro() == livro && emprestimo.estaAtivo()) {
                throw new IllegalStateException("O livro já está emprestado.");
            }
        }

        Emprestimo emprestimo = new Emprestimo(identificador, livro, usuario,
                dataEmprestimo, dataPrevistaDevolucao);
        emprestimos.add(emprestimo);
        return emprestimo;
    }

    public void registrarDevolucao(Emprestimo emprestimo, LocalDate dataDevolucao) {
        if (!emprestimos.contains(emprestimo)) {
            throw new IllegalArgumentException("O empréstimo não está registrado.");
        }

        if (!emprestimo.estaAtivo()) {
            throw new IllegalStateException("O empréstimo já foi devolvido.");
        }

        emprestimo.registrarDevolucao(dataDevolucao);
    }

    public List<Livro> getLivros() {
        return new ArrayList<>(livros);
    }

    public List<Usuario> getUsuarios() {
        return new ArrayList<>(usuarios);
    }

    public List<Emprestimo> getEmprestimos() {
        return new ArrayList<>(emprestimos);
    }
}
