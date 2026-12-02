package biblioteca;

public class Usuario {
    private int identificador;
    private String nome;
    private String matricula;

    public Usuario(int identificador, String nome, String matricula) {
        this.identificador = identificador;
        this.nome = nome;
        this.matricula = matricula;
    }

    public int getIdentificador() {
        return identificador;
    }

    public String getNome() {
        return nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public String toString() {
        return identificador + " - " + nome + " - " + matricula;
    }
}
