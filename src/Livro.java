import java.io.Serializable;

public class Livro implements Serializable, Comparable<Livro> {
    private static final long serialVersionUID = 1L; // Boa prática para serialização
    private String titulo;
    private String autor;
    private int ano;
    private boolean emprestado = false;

    public Livro(String titulo, String autor, int ano) {
        this.titulo = titulo;
        this.autor = autor;
        this.ano = ano;
    }

    // Getters e Setters
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public int getAno() { return ano; }
    public boolean isEmprestado() { return emprestado; }
    public void setEmprestado(boolean emprestado) { this.emprestado = emprestado; }

    @Override
    public int compareTo(Livro outro) {
        return this.titulo.compareToIgnoreCase(outro.getTitulo());
    }

    @Override
    public String toString() {
        return String.format("[%s] %s - %s (%d)", emprestado ? "EMPRESTADO" : "DISPONÍVEL", titulo, autor, ano);
    }
}