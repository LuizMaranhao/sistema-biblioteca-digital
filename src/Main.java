import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();

        // 1. Tenta carregar dados existentes do arquivo .dat
        biblioteca.carregarDados();

        // 2. Adiciona um livro de teste se a lista estiver vazia
        if (biblioteca.listarPorAno().isEmpty()) {
            biblioteca.cadastrarLivro(new Livro("Java Moderno", "João Dev", 2024));
        }

        System.out.println("=== Sistema de Biblioteca Digital ===");
        biblioteca.listarPorAno().forEach(System.out::println);

        // 3. Salva antes de fechar
        biblioteca.salvarDados();
        System.out.println("\nSistema finalizado com sucesso!");
    }
}
