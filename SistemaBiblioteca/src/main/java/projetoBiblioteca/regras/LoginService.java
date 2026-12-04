package projetoBiblioteca.regras;

import projetoBiblioteca.objects.Cliente;

public class LoginService {

    // Dados de acesso do funcionário
    private final String usuarioFuncionario = "admin";
    private final String senhaFuncionario = "1234";

    // Login do funcionário
    public boolean loginFuncionario(String usuario, String senha) {

        return usuarioFuncionario.equals(usuario)
                && senhaFuncionario.equals(senha);
    }

    // Login do cliente
    public Cliente loginCliente(String cpf, String senha,
                                BibliotecaService biblioteca) {

        Cliente cliente = biblioteca.buscarClientePorCpf(cpf);

        if (cliente != null && cliente.getSenha().equals(senha)) {
            return cliente;
        }

        return null;
    }

}