import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class Biblioteca {
    private List<Livro> livros = new ArrayList<>();
    private List<Usuario> usuarios = new ArrayList<>();
    private final String ARQUIVO_DADOS = "biblioteca.dat";

    public void cadastrarLivro(Livro l) { livros.add(l); }
    public void cadastrarUsuario(Usuario u) { usuarios.add(u); }

    // Busca com Stream (Case Insensitive)
    public Optional<Livro> buscarPorTitulo(String titulo) {
        return livros.stream()
                .filter(l -> l.getTitulo().equalsIgnoreCase(titulo))
                .findFirst();
    }

    // Empréstimo com Exception personalizada
    public void realizarEmprestimo(String tituloLivro) throws LivroIndisponivelException {
        Livro livro = buscarPorTitulo(tituloLivro)
                .orElseThrow(() -> new NoSuchElementException("Livro não encontrado."));

        if (livro.isEmprestado()) {
            throw new LivroIndisponivelException("O livro '" + tituloLivro + "' já está emprestado!");
        }
        livro.setEmprestado(true);
    }

    // Ordenação com Lambda (por Ano)
    public List<Livro> listarPorAno() {
        return livros.stream()
                .sorted(Comparator.comparingInt(Livro::getAno))
                .collect(Collectors.toList());
    }

    // Persistência de Dados (Serialização)
    public void salvarDados() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARQUIVO_DADOS))) {
            oos.writeObject(livros);
            oos.writeObject(usuarios);
            System.out.println("Dados salvos com sucesso!");
        } catch (IOException e) {
            System.err.println("Erro ao salvar: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public void carregarDados() {
        File file = new File(ARQUIVO_DADOS);
        if (!file.exists()) return;

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARQUIVO_DADOS))) {
            livros = (List<Livro>) ois.readObject();
            usuarios = (List<Usuario>) ois.readObject();
            System.out.println("Dados carregados!");
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Erro ao carregar: " + e.getMessage());
        }
    }
}
