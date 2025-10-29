import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String opcao = null;
        int menu = 0;

        while (menu == 0) {
            System.out.println("""
                    Escolha uma das opções abaixo
                    
                    1- Cadastrar os produtos e os preços
                    2- Total vendido a cada dia da semana
                    3- Média diaria
                    4- Dia com maior e menor venda
                    5- Custo de cada produto
                    6- Margem de lucro da semana
                    7- Listar todos os produtos cadastrados
                    8- Deletar um produto cadastrado
                    9- Sair
                    
                    """);

            opcao = sc.next();
            switch (opcao) {
                case "1":
                    System.out.println("Digite a quantidade de produtos que vai cadastrar");
                    int qntp = sc.nextInt();
                    Produtos.todosProdutos(qntp);
                    Produtos.cadastrarProdutos();
                    Produtos.precoCompra();
                    Produtos.precoVenda();
                    break;
                case "2":
                    Produtos.registrarVendas();
                    Produtos.totalVendidoDia();
                    break;
                case "3":
                    Produtos.mediaDiaria();
                    break;
                case "4":
                    Produtos.maiorMenorVenda();
                    break;
                case "5":
                    Produtos.custoProduto();
                    break;
                case "6":
                    Produtos.margemLucroSemana();
                    break;
                case "7":
                    Produtos.listarProdutos();
                    break;
                case "8":
                    Produtos.deletarProduto();
                    break;
                case "9":
                    System.out.println("Até mais");
                    menu++;
                    break;
                default:
                    System.out.println("Opção invalida");
                    break;

            }
        }
    }
}