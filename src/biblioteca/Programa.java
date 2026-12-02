package biblioteca;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public class Programa {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        LocalDate hoje = LocalDate.now();
        double valorMultaDiaria = 2.0;

        Livro livro1 = new Livro(1, "Dom Casmurro", "Machado de Assis", "Romance");
        Livro livro2 = new Livro(2, "O Cortiço", "Aluísio Azevedo", "Romance");
        Livro livro3 = new Livro(3, "Java para Iniciantes", "Maria Silva", "Tecnologia");
        Livro livro4 = new Livro(4, "Lógica de Programação", "João Santos", "Tecnologia");

        biblioteca.cadastrarLivro(livro1);
        biblioteca.cadastrarLivro(livro2);
        biblioteca.cadastrarLivro(livro3);
        biblioteca.cadastrarLivro(livro4);

        Usuario usuario1 = new Usuario(1, "Ana", "2026001");
        Usuario usuario2 = new Usuario(2, "Bruno", "2026002");

        biblioteca.cadastrarUsuario(usuario1);
        biblioteca.cadastrarUsuario(usuario2);

        biblioteca.registrarEmprestimo(1, livro1, usuario1,
                hoje.minusDays(15), hoje.minusDays(5));
        biblioteca.registrarEmprestimo(2, livro2, usuario2,
                hoje.minusDays(10), hoje.minusDays(2));
        Emprestimo emprestimoDevolvido = biblioteca.registrarEmprestimo(3, livro3, usuario1,
                hoje.minusDays(20), hoje.minusDays(10));
        biblioteca.registrarEmprestimo(4, livro4, usuario2,
                hoje.minusDays(2), hoje.plusDays(5));

        biblioteca.registrarDevolucao(emprestimoDevolvido, hoje.minusDays(8));

        System.out.println("LIVROS DA CATEGORIA ROMANCE");
        List<Livro> romances = RelatorioBiblioteca.filtrarLivrosPorCategoria(
                biblioteca.getLivros(), "Romance");
        romances.forEach(System.out::println);

        System.out.println("\nEMPRÉSTIMOS ATIVOS E ATRASADOS");
        List<Emprestimo> atrasados = RelatorioBiblioteca.selecionarEmprestimosAtrasados(
                biblioteca.getEmprestimos(), hoje);
        atrasados.forEach(System.out::println);

        System.out.println("\nRELATÓRIO DE MULTAS");
        List<String> detalhes = RelatorioBiblioteca.detalharMultas(
                biblioteca.getEmprestimos(), hoje, valorMultaDiaria);
        detalhes.forEach(System.out::println);
        double totalMultas = RelatorioBiblioteca.gerarRelatorioMultas(
                biblioteca.getEmprestimos(), hoje, valorMultaDiaria);
        System.out.printf("Total de multas: R$ %.2f%n", totalMultas);

        System.out.println("\nESTATÍSTICAS");
        Map<String, Integer> livrosPorCategoria = RelatorioBiblioteca.contarLivrosPorCategoria(
                biblioteca.getLivros());
        System.out.println("Livros por categoria: " + livrosPorCategoria);

        Map<String, Integer> emprestimosPorUsuario = RelatorioBiblioteca.contarEmprestimosPorUsuario(
                biblioteca.getUsuarios(), biblioteca.getEmprestimos());
        System.out.println("Empréstimos por usuário: " + emprestimosPorUsuario);

        int ativos = RelatorioBiblioteca.contarEmprestimosAtivos(biblioteca.getEmprestimos());
        System.out.println("Empréstimos ativos: " + ativos);

        int atrasadosImperativo = RelatorioBiblioteca.contarAtrasadosImperativo(
                biblioteca.getEmprestimos(), hoje);
        int atrasadosFuncional = RelatorioBiblioteca.contarAtrasadosFuncional(
                biblioteca.getEmprestimos(), hoje);
        System.out.println("Ativos em atraso - versão imperativa: " + atrasadosImperativo);
        System.out.println("Ativos em atraso - versão funcional: " + atrasadosFuncional);
        System.out.println("As duas versões têm o mesmo resultado: "
                + (atrasadosImperativo == atrasadosFuncional));
        System.out.printf("Valor total de multas: R$ %.2f%n", totalMultas);
    }
}
