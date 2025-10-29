import java.util.Scanner;

public class Produtos {

    private static int quantidadeProduto;
    private static String[] nomeP;
    private static double[] precoC;
    private static double[] precoV;
    private static double[][] vendiasDiarias;
    private static String[] diasSemana = {"Segunda", "Terça", "Quarta", "Quinta", "Sexta", "Sábado", "Domingo"};

    private static Scanner sc = new Scanner(System.in);

    public static void todosProdutos(int qntp) {
        quantidadeProduto = qntp;
        nomeP = new String[qntp];
        precoC = new double[qntp];
        precoV = new double[qntp];
        vendiasDiarias = new double[qntp][7]; // 7 dias da semana
    }

    public static void cadastrarProdutos() {
        for (int i = 0; i < nomeP.length; i++) {
            System.out.println("Digite o nome do produto " + (i + 1));
            nomeP[i] = sc.nextLine();
        }
        System.out.println("Produtos cadastrados:");
        for (String produto : nomeP) {
            System.out.println(produto);
        }
    }

    public static void precoCompra() {
        for (int i = 0; i < precoC.length; i++) {
            System.out.println("Digite o preço de compra do produto " + (i + 1));
            precoC[i] = sc.nextDouble();
        }
        System.out.println("Valores cadastrados:");
        for (double valor : precoC) {
            System.out.println(valor);
        }
    }

    public static void precoVenda() {
        for (int i = 0; i < precoV.length; i++) {
            System.out.println("Digite o preço de venda do produto " + (i + 1));
            precoV[i] = sc.nextDouble();
        }
        System.out.println("Valores cadastrados:");
        for (double valor : precoV) {
            System.out.println(valor);
        }
    }

    public static int pesquisarProduto(String nome) {
        for (int i = 0; i < nomeP.length; i++) {
            if (nomeP[i].equalsIgnoreCase(nome)) {
                return i;
            }
        }
        return -1;
    }


    public static void registrarVendas() {
        for (int dia = 0; dia < 7; dia++) {
            System.out.println("\n--- " + diasSemana[dia] + " ---");
            for (int i = 0; i < nomeP.length; i++) {
                System.out.println("Quantidade vendida de " + nomeP[i] + ":");
                int quantidade = sc.nextInt();
                vendiasDiarias[i][dia] = quantidade * precoV[i];
            }
        }
    }

    public static void totalVendidoDia() {
        System.out.println("\n=== Total Vendido por Dia ===");
        for (int dia = 0; dia < 7; dia++) {
            double total = 0;
            for (int i = 0; i < nomeP.length; i++) {
                total += vendiasDiarias[i][dia];
            }
            System.out.println(diasSemana[dia] + ": R$ " + String.format("%.2f", total));
        }
    }


    public static void mediaDiaria() {
        double totalSemana = 0;
        for (int dia = 0; dia < 7; dia++) {
            for (int i = 0; i < nomeP.length; i++) {
                totalSemana += vendiasDiarias[i][dia];
            }
        }
        double media = totalSemana / 7;
        System.out.println("\n=== Média Diária da Semana ===");
        System.out.println("Média: R$ " + String.format("%.2f", media));
    }


    public static void maiorMenorVenda() {
        double maiorVenda = 0;
        double menorVenda = Double.MAX_VALUE;
        int diaMaior = 0;
        int diaMenor = 0;

        for (int dia = 0; dia < 7; dia++) {
            double total = 0;
            for (int i = 0; i < nomeP.length; i++) {
                total += vendiasDiarias[i][dia];
            }
            if (total > maiorVenda) {
                maiorVenda = total;
                diaMaior = dia;
            }
            if (total < menorVenda) {
                menorVenda = total;
                diaMenor = dia;
            }
        }

        System.out.println("\n=== Maior e Menor Venda ===");
        System.out.println("Maior venda: " + diasSemana[diaMaior] + " - R$ " + String.format("%.2f", maiorVenda));
        System.out.println("Menor venda: " + diasSemana[diaMenor] + " - R$ " + String.format("%.2f", menorVenda));
    }


    public static void custoProduto() {
        System.out.println("\n=== Custo de Cada Produto ===");
        for (int i = 0; i < nomeP.length; i++) {
            System.out.println(nomeP[i] + ": R$ " + String.format("%.2f", precoC[i]));
        }
    }


    public static void margemLucroSemana() {
        double totalVendas = 0;
        double totalCustos = 0;

        for (int dia = 0; dia < 7; dia++) {
            for (int i = 0; i < nomeP.length; i++) {
                totalVendas += vendiasDiarias[i][dia];
                int quantidade = (int) (vendiasDiarias[i][dia] / precoV[i]);
                totalCustos += quantidade * precoC[i];
            }
        }

        double lucro = totalVendas - totalCustos;
        double margemPercentual = (lucro / totalVendas) * 100;

        System.out.println("\n=== Margem de Lucro da Semana ===");
        System.out.println("Total de Vendas: R$ " + String.format("%.2f", totalVendas));
        System.out.println("Total de Custos: R$ " + String.format("%.2f", totalCustos));
        System.out.println("Lucro: R$ " + String.format("%.2f", lucro));
        System.out.println("Margem de Lucro: " + String.format("%.2f", margemPercentual) + "%");
    }

    public static void listarProdutos() {
        System.out.println("\n=== Produtos Cadastrados ===");
        for (int i = 0; i < nomeP.length; i++) {
            System.out.println((i + 1) + ". " + nomeP[i] + " - Compra: R$ " + String.format("%.2f", precoC[i]) + " | Venda: R$ " + String.format("%.2f", precoV[i]));
        }
    }


    public static void deletarProduto() {
        System.out.println("\nDigite o nome do produto a deletar:");
        sc.nextLine(); // Limpar buffer
        String nomeDeletar = sc.nextLine();

        int indice = pesquisarProduto(nomeDeletar);

        if (indice == -1) {
            System.out.println("Produto não encontrado!");
            return;
        }

        for (int i = indice; i < nomeP.length - 1; i++) {
            nomeP[i] = nomeP[i + 1];
            precoC[i] = precoC[i + 1];
            precoV[i] = precoV[i + 1];
            for (int dia = 0; dia < 7; dia++) {
                vendiasDiarias[i][dia] = vendiasDiarias[i + 1][dia];
            }
        }

        quantidadeProduto--;
        System.out.println("Produto '" + nomeDeletar + "' deletado com sucesso!");
    }

}
