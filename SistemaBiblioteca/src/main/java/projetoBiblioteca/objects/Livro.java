package projetoBiblioteca.objects;

public class Livro {

    private int id;
    private String titulo;
    private String autor;
    private int quantidadeTotal;
    private int quantidadeDisponivel;

    // Construtor
    public Livro(int id, String titulo, String autor, int quantidadeTotal) {

        if (id <= 0 || titulo == null || titulo.trim().isEmpty()
                || autor == null || autor.trim().isEmpty()
                || quantidadeTotal <= 0) {
            throw new IllegalArgumentException("Dados do livro inválidos.");
        }

        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.quantidadeTotal = quantidadeTotal;
        this.quantidadeDisponivel = quantidadeTotal;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getQuantidadeTotal() {
        return quantidadeTotal;
    }

    public int getQuantidadeDisponivel() {
        return quantidadeDisponivel;
    }

    // Alterar título
    public void setTitulo(String titulo) {
        if (titulo != null && !titulo.trim().isEmpty()) {
            this.titulo = titulo;
        }
    }

    // Alterar autor
    public void setAutor(String autor) {
        if (autor != null && !autor.trim().isEmpty()) {
            this.autor = autor;
        }
    }

    // Alterar quantidade total
    public void setQuantidadeTotal(int quantidadeTotal) {
        int emprestados = this.quantidadeTotal - this.quantidadeDisponivel;

        if (quantidadeTotal > 0 && quantidadeTotal >= emprestados) {
            this.quantidadeTotal = quantidadeTotal;
            this.quantidadeDisponivel = quantidadeTotal - emprestados;
        }
    }

    // Emprestar livro
    public boolean emprestar() {
        if (quantidadeDisponivel > 0) {
            quantidadeDisponivel--;
            return true;
        }

        return false;
    }

    // Devolver livro
    public boolean devolver() {
        if (quantidadeDisponivel < quantidadeTotal) {
            quantidadeDisponivel++;
            return true;
        }

        return false;
    }
}
