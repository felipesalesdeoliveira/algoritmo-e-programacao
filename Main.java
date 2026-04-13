import java.util.ArrayList;
import java.util.Scanner;

class Funcionario {
    int matricula;
    String nome;
    int tipo; // 1 = padrão, 2 = comissionado, 3 = produção

    double valorVendas;
    double percentualComissao;

    int quantidadePecas;
    double valorPeca;

    public Funcionario(int matricula, String nome, int tipo) {
        this.matricula = matricula;
        this.nome = nome;
        this.tipo = tipo;
    }

    public double calcularExtra() {
        switch (tipo) {
            case 1:
                return 0.0;
            case 2:
                return valorVendas * (percentualComissao / 100.0);
            case 3:
                return quantidadePecas * valorPeca;
            default:
                return 0.0;
        }
    }

    public double calcularSalarioFinal() {
        return Main.SALARIO_FIXO + calcularExtra();
    }

    public String descricaoExtra() {
        switch (tipo) {
            case 1:
                return "Extras";
            case 2:
                return "Comissão";
            case 3:
                return "Produtividade";
            default:
                return "Extras";
        }
    }

    public String descricaoTipo() {
        switch (tipo) {
            case 1:
                return "Funcionário Padrão";
            case 2:
                return "Funcionário Comissionado";
            case 3:
                return "Funcionário Produção";
            default:
                return "Desconhecido";
        }
    }
}

public class Main {
    public static final double SALARIO_FIXO = 1500.0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Funcionario> funcionarios = new ArrayList<>();

        int opcao;

        do {
            System.out.println("\n===== SISTEMA DE FOLHA DE PAGAMENTO =====");
            System.out.println("1 - Cadastrar Funcionário Padrão");
            System.out.println("2 - Cadastrar Funcionário Comissionado");
            System.out.println("3 - Cadastrar Funcionário Produção");
            System.out.println("4 - Gerar Folha de Pagamento");
            System.out.println("0 - Sair do Programa");
            System.out.print("Escolha uma opção: ");

            opcao = sc.nextInt();
            sc.nextLine(); // limpar buffer

            switch (opcao) {
                case 1:
                    cadastrarFuncionarioPadrao(sc, funcionarios);
                    break;
                case 2:
                    cadastrarFuncionarioComissionado(sc, funcionarios);
                    break;
                case 3:
                    cadastrarFuncionarioProducao(sc, funcionarios);
                    break;
                case 4:
                    gerarFolhaPagamento(funcionarios);
                    break;
                case 0:
                    System.out.println("Encerrando o programa...");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }

        } while (opcao != 0);

        sc.close();
    }

    public static void cadastrarFuncionarioPadrao(Scanner sc, ArrayList<Funcionario> funcionarios) {
        System.out.println("\n--- Cadastro de Funcionário Padrão ---");

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("Matrícula: ");
        int matricula = sc.nextInt();
        sc.nextLine();

        if (matricula < 0) {
            System.out.println("Matrícula inválida.");
            return;
        }

        Funcionario f = new Funcionario(matricula, nome, 1);
        funcionarios.add(f);

        System.out.println("Funcionário padrão cadastrado com sucesso!");
    }

    public static void cadastrarFuncionarioComissionado(Scanner sc, ArrayList<Funcionario> funcionarios) {
        System.out.println("\n--- Cadastro de Funcionário Comissionado ---");

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("Matrícula: ");
        int matricula = sc.nextInt();

        System.out.print("Informe valor das vendas: ");
        double valorVendas = sc.nextDouble();

        System.out.print("Informe comissão percentual: ");
        double percentualComissao = sc.nextDouble();
        sc.nextLine();

        if (matricula < 0 || valorVendas < 0 || percentualComissao < 0) {
            System.out.println("Dados inválidos. Não são permitidos valores negativos.");
            return;
        }

        Funcionario f = new Funcionario(matricula, nome, 2);
        f.valorVendas = valorVendas;
        f.percentualComissao = percentualComissao;

        funcionarios.add(f);

        System.out.println("Funcionário comissionado cadastrado com sucesso!");
    }

    public static void cadastrarFuncionarioProducao(Scanner sc, ArrayList<Funcionario> funcionarios) {
        System.out.println("\n--- Cadastro de Funcionário Produção ---");

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("Matrícula: ");
        int matricula = sc.nextInt();

        System.out.print("Informe qtde de peças: ");
        int quantidadePecas = sc.nextInt();

        System.out.print("Informe valor da peça: ");
        double valorPeca = sc.nextDouble();
        sc.nextLine();

        if (matricula < 0 || quantidadePecas < 0 || valorPeca < 0) {
            System.out.println("Dados inválidos. Não são permitidos valores negativos.");
            return;
        }

        Funcionario f = new Funcionario(matricula, nome, 3);
        f.quantidadePecas = quantidadePecas;
        f.valorPeca = valorPeca;

        funcionarios.add(f);

        System.out.println("Funcionário produção cadastrado com sucesso!");
    }

    public static void gerarFolhaPagamento(ArrayList<Funcionario> funcionarios) {
        System.out.println("\n===== FOLHA DE PAGAMENTO =====");

        if (funcionarios.isEmpty()) {
            System.out.println("Nenhum funcionário cadastrado.");
            return;
        }

        System.out.println("Total de pessoas cadastradas: " + funcionarios.size());

        for (Funcionario f : funcionarios) {
            double extra = f.calcularExtra();
            double salarioFinal = f.calcularSalarioFinal();

            System.out.println("\nTipo: " + f.descricaoTipo());
            System.out.println("Nome: " + f.nome);
            System.out.println("Matrícula: " + f.matricula);
            System.out.println("Salário Fixo: " + SALARIO_FIXO);

            if (f.tipo == 2) {
                System.out.println("Valor das vendas: " + f.valorVendas);
                System.out.println("Percentual de comissão: " + f.percentualComissao + "%");
            } else if (f.tipo == 3) {
                System.out.println("Quantidade de peças: " + f.quantidadePecas);
                System.out.println("Valor por peça: " + f.valorPeca);
            }

            System.out.println(f.descricaoExtra() + ": " + extra);
            System.out.println("Salário final: " + salarioFinal);
        }
    }
}