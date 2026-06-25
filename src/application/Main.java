package application;

import model.Cliente;
import model.ContaBancaria;
import model.ContaCorrente;
import model.ContaPoupanca;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Main {

    private static List<Cliente> clientes = new ArrayList<>();
    private static List<ContaBancaria> contaBancarias = new ArrayList<>();

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Locale.setDefault(Locale.US);

        int menu = 1;

        while (menu != 0) {
            exibirMenuPrincipal();
            menu = scanner.nextInt();
            scanner.nextLine();
            switch (menu) {
                case 1:
                    System.out.println("Digite o nome: ");
                    String nome = scanner.nextLine();
                    System.out.println("Digite o CPF: ");
                    String cpf = scanner.nextLine();
                    Cliente novoCliente = new Cliente(nome, cpf);
                    clientes.add(novoCliente);
                    break;
                case 2:
                    System.out.println("Digite o CPF do cliente: ");
                    String cpfBusca = scanner.nextLine();

                    Cliente clienteEncontrado = null;

                    for (Cliente c : clientes) {
                        if (c.getCpf().equals(cpfBusca)) {
                            clienteEncontrado = c;
                            break;
                        }
                    }
                    if (clienteEncontrado == null) {
                        System.out.println("Cliente não encontrado!");
                        break;
                    }
                    System.out.println("Cliente encontrado: " + clienteEncontrado.getNome());
                    exibirMenuConta();
                    int tipoConta = scanner.nextInt();
                    scanner.nextLine();
                    if (tipoConta == 1) {
                        String numGerado = String.format("%05d", contaBancarias.size() + 1);
                        ContaCorrente contaCorrente = new ContaCorrente(numGerado, 0.0, clienteEncontrado, 200.0);
                        contaBancarias.add(contaCorrente);
                        exibirContaCorrente(numGerado);
                    } else {
                        String numGerado = String.format("%05d", contaBancarias.size() + 1);
                        ContaPoupanca contaPoupanca = new ContaPoupanca(numGerado, 0.0, clienteEncontrado);
                        contaBancarias.add(contaPoupanca);
                        exibirContaPoupanca(numGerado);
                    }
                    break;
                case 3:

                    System.out.println("Depósito");
                    System.out.println("Digite o número da conta: ");
                    String numeroDaConta = scanner.nextLine();

                    ContaBancaria contaEncontrada = null;
                    double deposito = 0;

                    for (ContaBancaria c : contaBancarias) {
                        if (c.getNumero().equals(numeroDaConta)) {
                            contaEncontrada = c;
                            System.out.println("conta encontrada");
                            System.out.println("Digite o valor do depósito: ");
                            deposito = scanner.nextDouble();
                            System.out.println("valor depositado " + deposito);
                            break;
                        }
                    }
                    if (contaEncontrada == null) {
                        System.out.println("nao achei nda");
                        break;
                    }
                    break;
                case 4:
                    break;
                case 5:
                    break;
                case 6:
                    break;
                case 7:
                    break;
                case 8:
                    break;
                case 9:
                    break;
                case 0:
                    System.out.println("Encerrando o Sistema");
                    break;
                default:
            }
        }

        scanner.close();
    }

    private static void exibirMenuPrincipal() {
        System.out.println("""
                =================================
                      BANCO JAVA DIGITAL
                =================================
                
                1 - Criar Cliente
                2 - Criar Conta
                3 - Depositar
                4 - Sacar
                5 - Transferir PIX
                6 - Consultar Saldo
                7 - Consultar Extrato
                8 - Listar Contas
                9 - Encerrar Conta
                0 - Sair
                
                Escolha uma opção:\s""");
    }

    private static void exibirMenuConta() {
        System.out.println("""
                Escolha o tipo de conta:
                1 - Conta Corrente
                2 - Conta Poupança
                Opção:\s""");
    }

    private static void exibirContaCorrente(String numeroConta) {
        System.out.printf("""
                   Conta Corrente criada com sucesso!
                
                Banco: 001
                Agência: 0001
                Conta: %s
                """, numeroConta);
    }

    private static void exibirContaPoupanca(String numeroConta) {
        System.out.printf("""
                Conta Poupança criada com sucesso!
                
                Banco: 001
                Agência: 0001
                Conta: %s
                """, numeroConta);
    }
}
