package biblioteca;

import java.time.LocalDate;

public class Emprestimo {
    private int identificador;
    private Livro livro;
    private Usuario usuario;
    private LocalDate dataEmprestimo;
    private LocalDate dataPrevistaDevolucao;
    private LocalDate dataEfetivaDevolucao;

    public Emprestimo(int identificador, Livro livro, Usuario usuario,
            LocalDate dataEmprestimo, LocalDate dataPrevistaDevolucao) {
        this.identificador = identificador;
        this.livro = livro;
        this.usuario = usuario;
        this.dataEmprestimo = dataEmprestimo;
        this.dataPrevistaDevolucao = dataPrevistaDevolucao;
        this.dataEfetivaDevolucao = null;
    }

    public int getIdentificador() {
        return identificador;
    }

    public Livro getLivro() {
        return livro;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public LocalDate getDataEmprestimo() {
        return dataEmprestimo;
    }

    public LocalDate getDataPrevistaDevolucao() {
        return dataPrevistaDevolucao;
    }

    public LocalDate getDataEfetivaDevolucao() {
        return dataEfetivaDevolucao;
    }

    public boolean estaAtivo() {
        return dataEfetivaDevolucao == null;
    }

    public boolean estaAtrasado(LocalDate dataReferencia) {
        return estaAtivo() && dataPrevistaDevolucao.isBefore(dataReferencia);
    }

    public void registrarDevolucao(LocalDate dataDevolucao) {
        dataEfetivaDevolucao = dataDevolucao;
    }

    public String toString() {
        String devolucao = dataEfetivaDevolucao == null ? "não devolvido" : dataEfetivaDevolucao.toString();
        return identificador + " - " + livro.getTitulo() + " - " + usuario.getNome()
                + " - empréstimo: " + dataEmprestimo
                + " - prevista: " + dataPrevistaDevolucao
                + " - devolução: " + devolucao;
    }
}
