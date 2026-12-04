package projetoBiblioteca.interacoes;

import projetoBiblioteca.objects.Livro;
import projetoBiblioteca.objects.Cliente;
import projetoBiblioteca.objects.Emprestimo;
import projetoBiblioteca.regras.BibliotecaService;
import projetoBiblioteca.regras.LoginService;
import java.util.ArrayList;

public class Main {

    // ATENÇÃO PROFESSOR THAINÃ. O NOTEBOOK DO
    // MATHEUS QUEBROU, NÓS DOIS ESTAMOS USANDO
    // SÓ O MEU PARA FAZER A ATIVIDADE




    public static void main(String[] args) {

        // Criando os serviços
        BibliotecaService biblioteca = new BibliotecaService();
        LoginService login = new LoginService();
        Menu menu = new Menu();

        // Cadastrando livros para teste
        biblioteca.cadastrarLivro("Dom Casmurro", "Machado de Assis", 5);
        biblioteca.cadastrarLivro("O Pequeno Principe", "Antoine de Saint-Exupery", 3);
        biblioteca.cadastrarLivro("A Hora da Estrela", "Clarice Lispector", 4);

        // Cadastrando clientes para teste
        biblioteca.cadastrarCliente(new Cliente("Joao", "12345678900", "123"));
        biblioteca.cadastrarCliente(new Cliente("Maria", "98765432100", "456"));

        int opcao;

        // Menu principal
        do {

            opcao = menu.menuInicial();

            switch (opcao) {

                case 1:

                    System.out.println("\n===== LOGIN DO CLIENTE =====");

                    System.out.print("Digite seu CPF: ");
                    String cpf = menu.lerTexto();

                    System.out.print("Digite sua senha: ");
                    String senha = menu.lerTexto();

                    Cliente cliente = login.loginCliente(cpf, senha, biblioteca);

                    if (cliente != null) {

                        System.out.println("\nBem-vindo(a), " + cliente.getNome() + "!");

                        int opcaoCliente;

                        do {
                            opcaoCliente = menu.menuCliente();

                            switch (opcaoCliente) {

                                case 1:
                                    listarLivros(biblioteca);
                                    break;

                                case 2:
                                    pesquisarLivro(menu, biblioteca);
                                    break;

                                case 3:

                                    System.out.println("\n===== MEUS EMPRESTIMOS =====");

                                    ArrayList<Emprestimo> emprestimos =
                                            biblioteca.consultarEmprestimos(cliente.getCpf());

                                    if (emprestimos.isEmpty()) {
                                        System.out.println("Voce nao possui emprestimos ativos.");
                                    } else {

                                        for (Emprestimo emprestimo : emprestimos) {

                                            System.out.println("\nID do emprestimo: " + emprestimo.getId());
                                            System.out.println("Livro: " + emprestimo.getLivro().getTitulo());
                                            System.out.println("Data: " + emprestimo.getDataEmprestimo());
                                        }
                                    }

                                    break;

                                case 4:

                                    System.out.println("\n===== MEU HISTORICO =====");

                                    ArrayList<Emprestimo> historico =
                                            biblioteca.consultarHistorico(cliente.getCpf());

                                    if (historico.isEmpty()) {
                                        System.out.println("Voce ainda nao possui historico.");
                                    } else {

                                        for (Emprestimo emprestimo : historico) {

                                            System.out.println("\nID do emprestimo: " + emprestimo.getId());
                                            System.out.println("Livro: " + emprestimo.getLivro().getTitulo());
                                            System.out.println("Data: " + emprestimo.getDataEmprestimo());

                                            if (emprestimo.isAtivo()) {
                                                System.out.println("Situacao: Emprestado");
                                            } else {
                                                System.out.println("Situacao: Devolvido");
                                            }
                                        }
                                    }

                                    break;

                                case 0:
                                    System.out.println("Saindo da conta...");
                                    break;

                                default:
                                    System.out.println("Opcao invalida.");
                            }

                        } while (opcaoCliente != 0);

                    } else {
                        System.out.println("\nCPF ou senha incorretos.");
                    }

                    break;

                case 2:

                    System.out.println("\n===== LOGIN DO FUNCIONARIO =====");

                    System.out.print("Usuario: ");
                    String usuario = menu.lerTexto();

                    System.out.print("Senha: ");
                    String senhaFuncionario = menu.lerTexto();

                    if (login.loginFuncionario(usuario, senhaFuncionario)) {

                        System.out.println("\nAcesso autorizado!");

                        int opcaoFuncionario;

                        do {

                            opcaoFuncionario = menu.menuFuncionario();

                            switch (opcaoFuncionario) {

                                case 1:
                                    cadastrarLivro(menu, biblioteca);
                                    break;

                                case 2:
                                    listarLivros(biblioteca);
                                    break;

                                case 3:
                                    pesquisarLivro(menu, biblioteca);
                                    break;

                                case 4:
                                    editarLivro(menu, biblioteca);
                                    break;

                                case 5:
                                    excluirLivro(menu, biblioteca);
                                    break;

                                case 6:
                                    cadastrarCliente(menu, biblioteca);
                                    break;

                                case 7:
                                    listarClientes(biblioteca);
                                    break;

                                case 8:
                                    realizarEmprestimo(menu, biblioteca);
                                    break;

                                case 9:
                                    registrarDevolucao(menu, biblioteca);
                                    break;

                                case 10:
                                    listarTodosEmprestimos(biblioteca);
                                    break;

                                case 0:
                                    System.out.println("Saindo da conta...");
                                    break;

                                default:
                                    System.out.println("Opcao invalida.");
                            }

                        } while (opcaoFuncionario != 0);

                    } else {
                        System.out.println("\nUsuario ou senha incorretos.");
                    }

                    break;

                case 3:

                    System.out.println("\nAcesso de visitante autorizado!");

                    int opcaoVisitante;

                    do {
                        opcaoVisitante = menu.menuVisitante();

                        switch (opcaoVisitante) {

                            case 1:
                                listarLivros(biblioteca);
                                break;

                            case 2:
                                pesquisarLivro(menu, biblioteca);
                                break;

                            case 0:
                                System.out.println("Voltando ao menu inicial...");
                                break;

                            default:
                                System.out.println("Opcao invalida.");
                        }

                    } while (opcaoVisitante != 0);

                    break;

                case 0:

                    System.out.println("\nSistema encerrado.");

                    break;

                default:

                    System.out.println("\nOpcao invalida.");

            }

        } while (opcao != 0);
    }

    // Listar livros cadastrados
    public static void listarLivros(BibliotecaService biblioteca) {

        System.out.println("\n===== LIVROS DA BIBLIOTECA =====");

        for (Livro livro : biblioteca.listarLivros()) {

            System.out.println("\nID: " + livro.getId());
            System.out.println("Titulo: " + livro.getTitulo());
            System.out.println("Autor: " + livro.getAutor());
            System.out.println("Quantidade total: " + livro.getQuantidadeTotal());
            System.out.println("Disponiveis: " + livro.getQuantidadeDisponivel());

            if (livro.getQuantidadeDisponivel() > 0) {
                System.out.println("Situacao: Disponivel");
            } else {
                System.out.println("Situacao: Indisponivel");
            }
        }
    }

    // Pesquisar livro pelo titulo
    public static void pesquisarLivro(Menu menu, BibliotecaService biblioteca) {

        System.out.print("\nDigite o titulo ou parte dele: ");
        String titulo = menu.lerTexto();

        ArrayList<Livro> encontrados = biblioteca.buscarLivroPorTitulo(titulo);

        if (encontrados.isEmpty()) {
            System.out.println("\nNenhum livro encontrado.");
        } else {

            System.out.println("\n===== RESULTADO DA PESQUISA =====");

            for (Livro livro : encontrados) {

                System.out.println("\nID: " + livro.getId());
                System.out.println("Titulo: " + livro.getTitulo());
                System.out.println("Autor: " + livro.getAutor());
                System.out.println("Disponiveis: " + livro.getQuantidadeDisponivel());
            }
        }
    }

    // Cadastrar livro
    // Cadastrar livro
    public static void cadastrarLivro(Menu menu, BibliotecaService biblioteca) {

        System.out.println("\n===== CADASTRAR LIVRO =====");

        System.out.print("Digite o titulo: ");
        String titulo = menu.lerTexto();

        System.out.print("Digite o autor: ");
        String autor = menu.lerTexto();

        System.out.print("Digite a quantidade de exemplares: ");
        int quantidade = menu.lerNumero();

        try {

            Livro livro = biblioteca.cadastrarLivro(
                    titulo,
                    autor,
                    quantidade
            );

            System.out.println("\nLivro cadastrado com sucesso!");
            System.out.println("ID gerado pelo sistema: " + livro.getId());

        } catch (IllegalArgumentException e) {

            System.out.println("\nNao foi possivel cadastrar o livro.");
            System.out.println("Verifique os dados informados.");
        }
    }

    // Editar livro
    public static void editarLivro(Menu menu, BibliotecaService biblioteca) {

        System.out.println("\n===== EDITAR LIVRO =====");

        System.out.print("Digite o ID do livro: ");
        int id = menu.lerNumero();

        Livro livro = biblioteca.buscarLivroPorId(id);

        if (livro == null) {
            System.out.println("\nLivro nao encontrado.");
            return;
        }

        System.out.print("Novo titulo: ");
        String titulo = menu.lerTexto();

        System.out.print("Novo autor: ");
        String autor = menu.lerTexto();

        System.out.print("Nova quantidade total: ");
        int quantidade = menu.lerNumero();

        if (biblioteca.editarLivro(id, titulo, autor, quantidade)) {
            System.out.println("\nLivro atualizado com sucesso!");
        } else {
            System.out.println("\nNao foi possivel editar o livro.");
        }
    }

    // Excluir livro
    public static void excluirLivro(Menu menu, BibliotecaService biblioteca) {

        System.out.println("\n===== EXCLUIR LIVRO =====");

        System.out.print("Digite o ID do livro: ");
        int id = menu.lerNumero();

        if (biblioteca.excluirLivro(id)) {
            System.out.println("\nLivro excluido com sucesso!");
        } else {
            System.out.println("\nNao foi possivel excluir o livro.");
            System.out.println("Verifique se o ID existe ou se ha exemplares emprestados.");
        }
    }

    // Cadastrar cliente
    public static void cadastrarCliente(Menu menu, BibliotecaService biblioteca) {

        System.out.println("\n===== CADASTRAR CLIENTE =====");

        System.out.print("Digite o nome: ");
        String nome = menu.lerTexto();

        System.out.print("Digite o CPF: ");
        String cpf = menu.lerTexto();

        System.out.print("Digite uma senha: ");
        String senha = menu.lerTexto();

        Cliente cliente = new Cliente(nome, cpf, senha);

        if (biblioteca.cadastrarCliente(cliente)) {
            System.out.println("\nCliente cadastrado com sucesso!");
        } else {
            System.out.println("\nNao foi possivel cadastrar o cliente.");
            System.out.println("Verifique se os campos estao preenchidos e se o CPF ja esta cadastrado.");
        }
    }

    // Listar clientes cadastrados
    public static void listarClientes(BibliotecaService biblioteca) {

        System.out.println("\n===== CLIENTES CADASTRADOS =====");

        if (biblioteca.listarClientes().isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }

        for (Cliente cliente : biblioteca.listarClientes()) {

            System.out.println("\nNome: " + cliente.getNome());
            System.out.println("CPF: " + cliente.getCpf());
        }
    }

    // Realizar emprestimo
    public static void realizarEmprestimo(Menu menu, BibliotecaService biblioteca) {

        System.out.println("\n===== REALIZAR EMPRESTIMO =====");

        System.out.print("Digite o CPF do cliente: ");
        String cpf = menu.lerTexto();

        Cliente cliente = biblioteca.buscarClientePorCpf(cpf);

        if (cliente == null) {
            System.out.println("\nCliente nao encontrado.");
            return;
        }

        System.out.print("Digite o ID do livro: ");
        int idLivro = menu.lerNumero();

        if (biblioteca.realizarEmprestimo(cpf, idLivro)) {
            System.out.println("\nEmprestimo realizado com sucesso!");
        } else {
            System.out.println("\nNao foi possivel realizar o emprestimo.");
            System.out.println("Verifique a disponibilidade ou o limite de emprestimos.");
        }
    }

    // Registrar devolucao
    public static void registrarDevolucao(Menu menu, BibliotecaService biblioteca) {

        System.out.println("\n===== REGISTRAR DEVOLUCAO =====");

        System.out.print("Digite o ID do emprestimo: ");
        int id = menu.lerNumero();

        if (biblioteca.realizarDevolucao(id)) {
            System.out.println("\nDevolucao registrada com sucesso!");
        } else {
            System.out.println("\nEmprestimo nao encontrado ou ja devolvido.");
        }
    }

    //Listar emprestimos
    public static void listarTodosEmprestimos(BibliotecaService biblioteca) {

        System.out.println("\n===== TODOS OS EMPRESTIMOS =====");

        ArrayList<Emprestimo> emprestimos = biblioteca.listarTodosEmprestimos();

        if (emprestimos.isEmpty()) {
            System.out.println("Nenhum emprestimo registrado.");
            return;
        }

        for (Emprestimo emprestimo : emprestimos) {

            System.out.println("\nID: " + emprestimo.getId());
            System.out.println("Cliente: " + emprestimo.getCliente().getNome());
            System.out.println("CPF: " + emprestimo.getCliente().getCpf());
            System.out.println("Livro: " + emprestimo.getLivro().getTitulo());
            System.out.println("Data: " + emprestimo.getDataEmprestimo());

            if (emprestimo.isAtivo()) {
                System.out.println("Situacao: Emprestado");
            } else {
                System.out.println("Situacao: Devolvido");
            }

            System.out.println("----------------------------");
        }
    }
}