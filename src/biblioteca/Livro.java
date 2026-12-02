package biblioteca;

public class Livro {
    private int identificador;
    private String titulo;
    private String autor;
    private String categoria;

    public Livro(int identificador, String titulo, String autor, String categoria) {
        this.identificador = identificador;
        this.titulo = titulo;
        this.autor = autor;
        this.categoria = categoria;
    }

    public int getIdentificador() {
        return identificador;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public String getCategoria() {
        return categoria;
    }

    public String toString() {
        return identificador + " - " + titulo + " - " + autor + " - " + categoria;
    }
}
