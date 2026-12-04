package projetoBiblioteca.interacoes;

import java.util.Scanner;

public class Menu {

    private Scanner scanner;

    public Menu() {
        scanner = new Scanner(System.in);
    }

    // Menu inicial
    public int menuInicial() {

        System.out.println("\n===== SISTEMA DA BIBLIOTECA =====");
        System.out.println("1 - Entrar como cliente");
        System.out.println("2 - Entrar como funcionario");
        System.out.println("3 - Acessar como visitante");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opcao: ");

        return lerNumero();
    }

    // Menu do cliente
    // Cadastros criados pra teste ---
    // João  Cpf: 12345678900 Senha: 123
    // Maria Cpf: 98765432100 Senha: 456
    public int menuCliente() {

        System.out.println("\n===== AREA DO CLIENTE =====");
        System.out.println("1 - Listar livros");
        System.out.println("2 - Pesquisar livro");
        System.out.println("3 - Consultar meus emprestimos");
        System.out.println("4 - Consultar meu historico");
        System.out.println("0 - Sair da conta");
        System.out.print("Escolha uma opcao: ");

        return lerNumero();
    }

    // Menu do funcionario  ---  Login Admin = admin; senha: 1234
    public int menuFuncionario() {

        System.out.println("\n===== AREA DO FUNCIONARIO =====");
        System.out.println("1 - Cadastrar livro");
        System.out.println("2 - Listar livros");
        System.out.println("3 - Pesquisar livro");
        System.out.println("4 - Editar livro");
        System.out.println("5 - Excluir livro");
        System.out.println("6 - Cadastrar cliente");
        System.out.println("7 - Listar clientes");
        System.out.println("8 - Realizar emprestimo");
        System.out.println("9 - Registrar devolucao");
        System.out.println("10 - Consultar emprestimos");
        System.out.println("0 - Sair da conta");
        System.out.print("Escolha uma opcao: ");

        return lerNumero();
    }

    // Menu do visitante
    public int menuVisitante() {

        System.out.println("\n===== ACESSO DE VISITANTE =====");
        System.out.println("1 - Listar livros");
        System.out.println("2 - Pesquisar livro");
        System.out.println("0 - Voltar ao menu inicial");
        System.out.print("Escolha uma opcao: ");

        return scanner.nextInt();
    }

    // Ler texto digitado
    public String lerTexto() {
        return scanner.nextLine();
    }

    // Ler numero inteiro
    public int lerNumero() {
        return Integer.parseInt(scanner.nextLine());
    }

}