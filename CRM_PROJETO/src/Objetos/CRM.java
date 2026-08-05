package Objetos;

import java.util.List;
import java.util.Scanner;

public class CRM {
    private static final Scanner input = new Scanner(System.in);
    private static final Objetos.ClienteRepository repositorio = new Objetos.ClienteRepository();

    public static void main(String[] args) {
        int resposta;
        do {
            exibirMenu();
            resposta = lerOpcao();

            switch (resposta) {
                case 1:
                    cadastrarCliente();
                    break;
                case 2:
                    consultarCliente();
                    break;
                case 3:
                    alterarCliente();
                    break;
                case 4:
                    exibirRelatorio();
                    break;
                case 5:
                    excluirCliente();
                    break;
                case 6:
                    exibirAuditoria();
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (resposta != 0);

        input.close();
    }

    private static void exibirMenu() {
        System.out.println("\n[1] Para cadastrar");
        System.out.println("[2] Para consultar");
        System.out.println("[3] Para alterar");
        System.out.println("[4] Para o relatório");
        System.out.println("[5] Para excluir");
        System.out.println("[6] Para a auditoria");
        System.out.println("[0] Para sair");
        System.out.print("Escolha uma opção: ");
    }

    private static int lerOpcao() {
        while (!input.hasNextInt()) {
            System.out.println("Digite um número válido!");
            input.next();
        }
        int opcao = input.nextInt();
        input.nextLine();
        return opcao;
    }

    private static void cadastrarCliente() {
        System.out.println("Digite o nome");
        String nome = input.nextLine();
        System.out.println("Digite o CPF");
        String cpf = input.nextLine();
        System.out.println("Digite a data de nascimento");
        String data = input.nextLine();
        System.out.println("Digite o email");
        String email = input.nextLine();
        System.out.println("Digite a cidade");
        String cidade = input.nextLine();
        System.out.println("Digite o telefone");
        String telefone = input.nextLine();
        System.out.println("Digite o estado");
        String estado = input.nextLine();

        Cliente cliente = new Cliente(nome, cpf, data, email, cidade, telefone, estado);
        repositorio.cadastrar(cliente);
        System.out.println("Cliente cadastrado com sucesso!");
    }

    private static void consultarCliente() {
        System.out.println("Digite o CPF do cliente que deseja consultar");
        String cpf = input.nextLine();
        Cliente cliente = repositorio.consultarPorCpf(cpf);
        if (cliente != null) {
            System.out.println(cliente);
        } else {
            System.out.println("Cliente não encontrado!");
        }
    }

    private static void alterarCliente() {
        System.out.println("Digite o CPF do cliente que deseja alterar");
        String cpf = input.nextLine();
        Cliente existente = repositorio.consultarPorCpf(cpf);
        if (existente == null) {
            System.out.println("Cliente não encontrado!");
            return;
        }

        System.out.println("Digite o novo nome");
        String nome = input.nextLine();
        System.out.println("Digite o novo CPF");
        String novoCpf = input.nextLine();
        System.out.println("Digite a nova data de nascimento");
        String data = input.nextLine();
        System.out.println("Digite o novo email");
        String email = input.nextLine();
        System.out.println("Digite a nova cidade");
        String cidade = input.nextLine();
        System.out.println("Digite o novo telefone");
        String telefone = input.nextLine();
        System.out.println("Digite o novo estado");
        String estado = input.nextLine();

        Cliente novosDados = new Cliente(nome, novoCpf, data, email, cidade, telefone, estado);
        repositorio.alterar(cpf, novosDados);
        System.out.println("Cliente alterado com sucesso!");
    }

    private static void exibirRelatorio() {
        List<Cliente> clientes = repositorio.listarTodos();
        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }
        System.out.println("===== Relatório de Clientes =====");
        for (Cliente c : clientes) {
            System.out.println(c);
            System.out.println("----------------------------------");
        }
        System.out.println("Total de clientes: " + clientes.size());
    }

    private static void excluirCliente() {
        System.out.println("Digite o CPF do cliente a excluir");
        String cpf = input.nextLine();
        boolean removido = repositorio.excluir(cpf);
        if (removido) {
            System.out.println("Cliente excluído com sucesso!");
        } else {
            System.out.println("Cliente não encontrado!");
        }
    }

    private static void exibirAuditoria() {
        List<String> registros = repositorio.getAuditoria();
        if (registros.isEmpty()) {
            System.out.println("Nenhum registro de auditoria.");
            return;
        }
        System.out.println("===== Auditoria =====");
        for (String registro : registros) {
            System.out.println(registro);
        }
    }
}