package biblioteca;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class RelatorioBiblioteca {
    public static List<Livro> filtrarLivrosPorCategoria(List<Livro> livros, String categoria) {
        return livros.stream()
                .filter(livro -> livro.getCategoria().equalsIgnoreCase(categoria))
                .toList();
    }

    public static double calcularMulta(long diasAtraso, double valorMultaDiaria) {
        if (diasAtraso <= 0) {
            return 0.0;
        }
        return diasAtraso * valorMultaDiaria;
    }

    public static List<Emprestimo> selecionarEmprestimosAtrasados(
            List<Emprestimo> emprestimos, LocalDate dataReferencia) {
        return emprestimos.stream()
                .filter(emprestimo -> emprestimo.estaAtrasado(dataReferencia))
                .toList();
    }

    public static double gerarRelatorioMultas(List<Emprestimo> emprestimos,
            LocalDate dataReferencia, double valorMultaDiaria) {
        return emprestimos.stream()
                .filter(emprestimo -> emprestimo.estaAtrasado(dataReferencia))
                .map(emprestimo -> ChronoUnit.DAYS.between(
                        emprestimo.getDataPrevistaDevolucao(), dataReferencia))
                .map(dias -> calcularMulta(dias, valorMultaDiaria))
                .reduce(0.0, (total, multa) -> total + multa);
    }

    public static Map<String, Integer> contarLivrosPorCategoria(List<Livro> livros) {
        Map<String, Integer> quantidades = new LinkedHashMap<>();
        for (Livro livro : livros) {
            String categoria = livro.getCategoria();
            int quantidadeAtual = quantidades.getOrDefault(categoria, 0);
            quantidades.put(categoria, quantidadeAtual + 1);
        }
        return quantidades;
    }

    public static Map<String, Integer> contarEmprestimosPorUsuario(List<Usuario> usuarios,
            List<Emprestimo> emprestimos) {
        Map<String, Integer> quantidades = new LinkedHashMap<>();
        for (Usuario usuario : usuarios) {
            int quantidade = 0;
            for (Emprestimo emprestimo : emprestimos) {
                if (emprestimo.getUsuario() == usuario) {
                    quantidade++;
                }
            }
            quantidades.put(usuario.getNome(), quantidade);
        }
        return quantidades;
    }

    public static int contarEmprestimosAtivos(List<Emprestimo> emprestimos) {
        int quantidade = 0;
        for (Emprestimo emprestimo : emprestimos) {
            if (emprestimo.estaAtivo()) {
                quantidade++;
            }
        }
        return quantidade;
    }

    public static int contarAtrasadosImperativo(List<Emprestimo> emprestimos,
            LocalDate dataReferencia) {
        int quantidade = 0;
        for (Emprestimo emprestimo : emprestimos) {
            if (emprestimo.estaAtrasado(dataReferencia)) {
                quantidade++;
            }
        }
        return quantidade;
    }

    public static int contarAtrasadosFuncional(List<Emprestimo> emprestimos,
            LocalDate dataReferencia) {
        return emprestimos.stream()
                .filter(emprestimo -> emprestimo.estaAtrasado(dataReferencia))
                .map(emprestimo -> 1)
                .reduce(0, (total, quantidade) -> total + quantidade);
    }

    public static List<String> detalharMultas(List<Emprestimo> emprestimos,
            LocalDate dataReferencia, double valorMultaDiaria) {
        List<String> detalhes = new ArrayList<>();
        for (Emprestimo emprestimo : selecionarEmprestimosAtrasados(emprestimos, dataReferencia)) {
            long dias = ChronoUnit.DAYS.between(emprestimo.getDataPrevistaDevolucao(), dataReferencia);
            double multa = calcularMulta(dias, valorMultaDiaria);
            detalhes.add(emprestimo.getLivro().getTitulo() + " - " + dias
                    + " dias - R$ " + String.format("%.2f", multa));
        }
        return detalhes;
    }
}
