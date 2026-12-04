package projetoBiblioteca.regras;

import projetoBiblioteca.objects.Livro;
import projetoBiblioteca.objects.Cliente;
import projetoBiblioteca.objects.Emprestimo;

import java.util.ArrayList;

public class BibliotecaService {

    private ArrayList<Livro> livros;
    private ArrayList<Cliente> clientes;
    private ArrayList<Emprestimo> emprestimos;
    private int proximoIdLivro = 1;

    // Construtor
    public BibliotecaService() {
        livros = new ArrayList<>();
        clientes = new ArrayList<>();
        emprestimos = new ArrayList<>();
    }

    // Cadastrar livro
    // Cadastrar livro com ID automatico
    public Livro cadastrarLivro(String titulo, String autor, int quantidadeTotal) {

        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("O titulo nao pode ficar vazio.");
        }

        if (autor == null || autor.trim().isEmpty()) {
            throw new IllegalArgumentException("O autor nao pode ficar vazio.");
        }

        if (quantidadeTotal <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
        }

        Livro novoLivro = new Livro(
                proximoIdLivro,
                titulo,
                autor,
                quantidadeTotal
        );

        livros.add(novoLivro);

        proximoIdLivro++;

        return novoLivro;
    }

    // Listar todos os livros
    public ArrayList<Livro> listarLivros() {
        return livros;
    }

    // Buscar livro pelo ID
    public Livro buscarLivroPorId(int id) {

        for (Livro livro : livros) {
            if (livro.getId() == id) {
                return livro;
            }
        }

        return null;
    }

    // Buscar livro pelo título
    public ArrayList<Livro> buscarLivroPorTitulo(String titulo) {

        ArrayList<Livro> encontrados = new ArrayList<>();

        for (Livro livro : livros) {
            if (livro.getTitulo().toLowerCase().contains(titulo.toLowerCase())) {
                encontrados.add(livro);
            }
        }

        return encontrados;
    }

    // Excluir livro
    public boolean excluirLivro(int id) {

        Livro livro = buscarLivroPorId(id);

        if (livro == null) {
            return false;
        }

        if (livro.getQuantidadeDisponivel() != livro.getQuantidadeTotal()) {
            return false;
        }

        livros.remove(livro);
        return true;
    }

    // Cadastrar cliente
    public boolean cadastrarCliente(Cliente cliente) {

        if (cliente == null) {
            return false;
        }

        if (cliente.getNome() == null || cliente.getNome().trim().isEmpty()) {
            return false;
        }

        if (cliente.getCpf() == null || cliente.getCpf().trim().isEmpty()) {
            return false;
        }

        if (cliente.getSenha() == null || cliente.getSenha().trim().isEmpty()) {
            return false;
        }

        if (buscarClientePorCpf(cliente.getCpf()) != null) {
            return false;
        }

        clientes.add(cliente);
        return true;
    }

    // Listar todos os clientes
    public ArrayList<Cliente> listarClientes() {
        return clientes;
    }

    // Buscar cliente pelo CPF
    public Cliente buscarClientePorCpf(String cpf) {

        for (Cliente cliente : clientes) {
            if (cliente.getCpf().equals(cpf)) {
                return cliente;
            }
        }

        return null;
    }

    // Excluir cliente
    public boolean excluirCliente(String cpf) {

        Cliente cliente = buscarClientePorCpf(cpf);

        if (cliente == null) {
            return false;
        }

        // Verifica se o cliente possui empréstimos ativos
        for (Emprestimo emprestimo : emprestimos) {
            if (emprestimo.getCliente().getCpf().equals(cpf)
                    && emprestimo.isAtivo()) {
                return false;
            }
        }

        clientes.remove(cliente);
        return true;
    }

    // Realizar empréstimo
    public boolean realizarEmprestimo(String cpf, int idLivro) {

        Cliente cliente = buscarClientePorCpf(cpf);
        Livro livro = buscarLivroPorId(idLivro);

        // Verifica se o cliente e o livro existem
        if (cliente == null || livro == null) {
            return false;
        }

        // Conta os empréstimos ativos do cliente
        int quantidadeEmprestimos = 0;

        for (Emprestimo emprestimo : emprestimos) {
            if (emprestimo.getCliente().getCpf().equals(cliente.getCpf())
                    && emprestimo.isAtivo()) {
                quantidadeEmprestimos++;
            }
        }

        // Limite máximo de três empréstimos
        if (quantidadeEmprestimos >= 3) {
            return false;
        }

        // Verifica se existe exemplar disponível
        if (!livro.emprestar()) {
            return false;
        }

        // Cria e registra o empréstimo
        int novoId = emprestimos.size() + 1;

        Emprestimo novoEmprestimo = new Emprestimo(novoId, cliente, livro);

        emprestimos.add(novoEmprestimo);

        return true;
    }

    // Registrar devolução
    public boolean realizarDevolucao(int idEmprestimo) {

        for (Emprestimo emprestimo : emprestimos) {

            if (emprestimo.getId() == idEmprestimo
                    && emprestimo.isAtivo()) {

                if (emprestimo.getLivro().devolver()) {

                    emprestimo.setAtivo(false);

                    return true;
                }
            }
        }

        return false;
    }

    // Consultar empréstimos de um cliente
    public ArrayList<Emprestimo> consultarEmprestimos(String cpf) {

        ArrayList<Emprestimo> resultado = new ArrayList<>();

        for (Emprestimo emprestimo : emprestimos) {

            if (emprestimo.getCliente().getCpf().equals(cpf)
                    && emprestimo.isAtivo()) {

                resultado.add(emprestimo);
            }
        }

        return resultado;
    }

    // Consultar histórico de empréstimos de um cliente
    public ArrayList<Emprestimo> consultarHistorico(String cpf) {

        ArrayList<Emprestimo> resultado = new ArrayList<>();

        for (Emprestimo emprestimo : emprestimos) {

            if (emprestimo.getCliente().getCpf().equals(cpf)) {
                resultado.add(emprestimo);
            }
        }

        return resultado;
    }

    // Listar todos os empréstimos
    public ArrayList<Emprestimo> listarTodosEmprestimos() {
        return emprestimos;
    }

    // Editar informações de um livro
    public boolean editarLivro(int id, String titulo, String autor,
                               int quantidadeTotal) {

        Livro livro = buscarLivroPorId(id);

        if (livro == null) {
            return false;
        }

        if (titulo == null || titulo.trim().isEmpty()) {
            return false;
        }

        if (autor == null || autor.trim().isEmpty()) {
            return false;
        }

        if (quantidadeTotal <= 0) {
            return false;
        }

        int emprestados = livro.getQuantidadeTotal()
                - livro.getQuantidadeDisponivel();

        if (quantidadeTotal < emprestados) {
            return false;
        }

        livro.setTitulo(titulo);
        livro.setAutor(autor);
        livro.setQuantidadeTotal(quantidadeTotal);

        return true;
    }
}