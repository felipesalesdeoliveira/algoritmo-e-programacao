import java.util.ArrayList;
import java.util.Scanner;

/**
 * Felipe, Davi e Gustavo - Sistema de Folha de Pagamento
 */
public class Main {
    private final ArrayList<Funcionario> funcionarios = new ArrayList<>();
    private final Scanner entrada = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao = 0;
        Main programa = new Main();

        System.out.println("\nFelipe, Davi e Gustavo - Sistema de Folha de Pagamento");

        do {
            System.out.println("\n1 - Cadastrar Funcionário Padrão");
            System.out.println("2 - Cadastrar Funcionário Comissionado");
            System.out.println("3 - Cadastrar Funcionário Produção");
            System.out.println("4 - Gerar Folha de Pagamento");
            System.out.println("0 - Sair do Programa");
            System.out.print("Escolha uma opção: ");
            opcao = programa.entrada.nextInt();
            programa.entrada.nextLine();

            switch (opcao) {
                case 0:
                    break;
                case 1:
                    programa.cadastrarPadrao();
                    break;
                case 2:
                    programa.cadastrarComissionado();
                    break;
                case 3:
                    programa.cadastrarProducao();
                    break;
                case 4:
                    programa.folhaPagamento();
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 0);

        programa.entrada.close();
    }

    private void cadastrarPadrao() {
        int matricula;

        System.out.print("\nNome: ");
        String nome = entrada.nextLine();

        do {
            System.out.print("Matrícula: ");
            matricula = entrada.nextInt();
            entrada.nextLine();
            if (matricula < 0) {
                System.out.println("Matrícula inválida!");
            }
        } while (matricula < 0);

        funcionarios.add(new FuncionarioPadrao(nome, matricula));
    }

    private void cadastrarComissionado() {
        int matricula;
        double vendas;
        int perc;

        System.out.print("\nNome: ");
        String nome = entrada.nextLine();

        do {
            System.out.print("Matrícula: ");
            matricula = entrada.nextInt();
            if (matricula < 0) {
                System.out.println("Matrícula inválida!");
            }
        } while (matricula < 0);

        do {
            System.out.print("Informe valor das vendas: ");
            vendas = entrada.nextDouble();
            if (vendas < 0) {
                System.out.println("Valor inválido!");
            }
        } while (vendas < 0);

        do {
            System.out.print("Informe comissão percentual: ");
            perc = entrada.nextInt();
            if (perc < 0) {
                System.out.println("Percentual inválido!");
            }
        } while (perc < 0);

        entrada.nextLine();
        funcionarios.add(new FuncionarioComissionado(nome, matricula, vendas, perc));
    }

    private void cadastrarProducao() {
        int matricula;
        int quantidade;
        double valorPeca;

        System.out.print("\nNome: ");
        String nome = entrada.nextLine();

        do {
            System.out.print("Matrícula: ");
            matricula = entrada.nextInt();
            if (matricula < 0) {
                System.out.println("Matrícula inválida!");
            }
        } while (matricula < 0);

        do {
            System.out.print("Informe qtde de peças: ");
            quantidade = entrada.nextInt();
            if (quantidade < 0) {
                System.out.println("Quantidade inválida!");
            }
        } while (quantidade < 0);

        do {
            System.out.print("Informe valor da peça: ");
            valorPeca = entrada.nextDouble();
            if (valorPeca < 0) {
                System.out.println("Valor inválido!");
            }
        } while (valorPeca < 0);

        entrada.nextLine();
        funcionarios.add(new FuncionarioProducao(nome, matricula, quantidade, valorPeca));
    }

    private void folhaPagamento() {
        if (funcionarios.isEmpty()) {
            System.out.println("\nTotal de pessoas cadastradas: 0");
            return;
        }

        System.out.println("\nTotal de pessoas cadastradas: " + funcionarios.size());

        for (Funcionario f : funcionarios) {
            System.out.println();
            System.out.println("Nome: " + f.nome);
            System.out.println("Matrícula: " + f.matricula);
            System.out.println("Salário Fixo: " + f.salarioFixo);

            if (f instanceof FuncionarioComissionado) {
                FuncionarioComissionado c = (FuncionarioComissionado) f;
                System.out.println("Valor total das vendas: " + c.vendasMes);
                System.out.println("Percentual de comissão: " + c.percentualComissao);
                System.out.println("Comissão: " + c.valorComissao);
                System.out.println("Salário final: " + c.salarioFinal);
            } else if (f instanceof FuncionarioProducao) {
                FuncionarioProducao p = (FuncionarioProducao) f;
                System.out.println("Quantidade de peças produzidas: " + p.quantidadeProduzida);
                System.out.println("Valor da peça: " + p.valorPorPeca);
                System.out.println("Produtividade: " + p.bonusProdutividade);
                System.out.println("Salário final: " + p.salarioFinal);
            } else {
                System.out.println("Extras: " + 0.0);
                System.out.println("Salário final: " + f.salarioFixo);
            }
        }
    }
}

class Funcionario {
    String nome;
    int matricula;
    static final double SALARIO_BASE = 1500.0;
    double salarioFixo;

    Funcionario(String nome, int matricula) {
        this.nome = nome;
        this.matricula = matricula;
        this.salarioFixo = SALARIO_BASE;
    }
}

class FuncionarioPadrao extends Funcionario {
    FuncionarioPadrao(String nome, int matricula) {
        super(nome, matricula);
    }
}

class FuncionarioComissionado extends Funcionario {
    double vendasMes;
    int percentualComissao;
    double valorComissao;
    double salarioFinal;

    FuncionarioComissionado(String nome, int matricula, double vendas, int perc) {
        super(nome, matricula);
        this.vendasMes = vendas;
        this.percentualComissao = perc;
        this.valorComissao = vendas * (perc / 100.0);
        this.salarioFinal = this.salarioFixo + this.valorComissao;
    }
}

class FuncionarioProducao extends Funcionario {
    int quantidadeProduzida;
    double valorPorPeca;
    double bonusProdutividade;
    double salarioFinal;

    FuncionarioProducao(String nome, int matricula, int quantidadeProduzida, double valorPorPeca) {
        super(nome, matricula);
        this.quantidadeProduzida = quantidadeProduzida;
        this.valorPorPeca = valorPorPeca;
        this.bonusProdutividade = valorPorPeca * quantidadeProduzida;
        this.salarioFinal = this.salarioFixo + this.bonusProdutividade;
    }
}
