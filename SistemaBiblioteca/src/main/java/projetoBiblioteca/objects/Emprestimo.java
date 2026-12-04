package projetoBiblioteca.objects;

import java.time.LocalDate;

public class Emprestimo {

    private int id;
    private Cliente cliente;
    private Livro livro;
    private LocalDate dataEmprestimo;
    private boolean ativo;

    // Construtor
    public Emprestimo(int id, Cliente cliente, Livro livro) {
        this.id = id;
        this.cliente = cliente;
        this.livro = livro;
        this.dataEmprestimo = LocalDate.now();
        this.ativo = true;
    }

    // Getters
    public int getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Livro getLivro() {
        return livro;
    }

    public LocalDate getDataEmprestimo() {
        return dataEmprestimo;
    }

    public boolean isAtivo() {
        return ativo;
    }

    // Setters
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public void setLivro(Livro livro) {
        this.livro = livro;
    }

    public void setDataEmprestimo(LocalDate dataEmprestimo) {
        this.dataEmprestimo = dataEmprestimo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }
}