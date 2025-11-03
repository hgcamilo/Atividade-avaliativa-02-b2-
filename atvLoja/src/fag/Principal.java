package fag;

import java.util.Scanner;
import fag.objetos.Caixa;
import fag.objetos.Produto;
import java.util.ArrayList;
import java.util.List;

public class Principal {

    static Scanner scan = new Scanner(System.in);
    static List<Produto> produtos = new ArrayList<>();
    static String Carrinhos[][] = new String[10][3];
    static int iCarrinho = 0;
    static Caixa caixa = new Caixa();

    public static void PopularProdutos() {
        Produto Produto1 = new Produto("Pera", 5, 5);
        Produto Produto2 = new Produto("Sanduiche", 15, 5);
        Produto Produto3 = new Produto("Sorvete", 35, 5);
        produtos.add(Produto1);
        produtos.add(Produto2);
        produtos.add(Produto3);
    }

    public static void main(String[] args) {

        String nome = null;
        int qtd = 0;

        PopularProdutos();

        int opc = 100;

        while (opc != 0) {
            System.out.println("\nDigite 1 para cadastrar produto\nDigite 2 para selecionar produtos\nDigite 3 para finalizar compra");
            System.out.println("Digite 4 para exibir caixa\nDigite 0 para sair\n");
            opc = scan.nextInt();
            scan.nextLine();

            switch (opc) {
                case 1:
                    CadastrarProduto();
                    break;
                case 2:
                    ExibirProdutos();
                    ComprarProduto(nome, qtd);
                    break;
                case 3:
                    FinalizarCompra();
                    break;
                case 4:
                    ExibirCaixa();
                    break;
                case 0:
                	break;
                default:
                    System.out.println("Opção invalida");
            }
        }
    }

    public static void FinalizarCompra() {
        if (iCarrinho == 0) {
            System.out.println("Nenhum item selecionado");
            return;
        }

        double total = 0;
        System.out.println("Carrinho:");
        for (int i = 0; i < iCarrinho; i++) {
            String nome = Carrinhos[i][0];
            int qtd = Integer.parseInt(Carrinhos[i][1]);
            double preco = Double.parseDouble(Carrinhos[i][2]);
            double subtotal = qtd * preco;
            total += subtotal;
            System.out.println("Produto: " + nome + " | Quantidade: " + qtd + " | Preço: " + preco + " | Subtotal: " + subtotal);
        }
        System.out.println("total da compra: R$ " + total);

        System.out.print("Digite o valor pago: ");
        double pago = scan.nextDouble();
        scan.nextLine();

        if (pago < total) {
            System.out.println("Saldo insuficiente. Compra cancelada.");
            return;
        }

        double troco = pago - total;

        if (troco == 0) {
            System.out.println("Pagamento exato. Compra finalizada com sucesso!");
            iCarrinho = 0;
            return;
        }

        if (DarTroco(troco)) {
            System.out.println("Compra finalizada com sucesso!");
            iCarrinho = 0;
        } else {
            System.out.println("Não há notas suficientes para dar o troco. Compra cancelada.");
        }
    }

    public static boolean DarTroco(double troco) {
        int notas50 = caixa.getCinquenta();
        int notas20 = caixa.getVinte();
        int notas10 = caixa.getDez();

        int troco50 = 0, troco20 = 0, troco10 = 0;

        double restante = troco;

        while (restante >= 50 && notas50 > 0) {
            restante -= 50;
            notas50--;
            troco50++;
        }

        while (restante >= 20 && notas20 > 0) {
            restante -= 20;
            notas20--;
            troco20++;
        }

        while (restante >= 10 && notas10 > 0) {
            restante -= 10;
            notas10--;
            troco10++;
        }

        if (restante == 0) {
            caixa.setCinquenta(notas50);
            caixa.setVinte(notas20);
            caixa.setDez(notas10);

            System.out.println("Troco de R$ " + troco + " entregue:");
            if (troco50 > 0) System.out.println("Notas de 50: " + troco50);
            if (troco20 > 0) System.out.println("Notas de 20: " + troco20);
            if (troco10 > 0) System.out.println("Notas de 10: " + troco10);
            return true;
        } else {
            return false;
        }
    }

    public static void ExibirCaixa() {
        double total = caixa.getCinquenta() * 50 + caixa.getVinte() * 20 + caixa.getDez() * 10;
        System.out.println("Saldo do Caixa:");
        System.out.println("Notas de 50: " + caixa.getCinquenta());
        System.out.println("Notas de 20: " + caixa.getVinte());
        System.out.println("Notas de 10: " + caixa.getDez());
        System.out.println("Total em caixa: R$ " + total);
    }

    public static void ComprarProduto(String nome, int qtd) {
        System.out.print("Escreva o nome do produto que deseja comprar: ");
        nome = scan.nextLine();
        boolean encontrado = false;

        for (Produto Produto : produtos) {
            if (Produto.getNome().equalsIgnoreCase(nome)) {
                encontrado = true;
                System.out.print("Digite a quantidade: ");
                qtd = scan.nextInt();
                scan.nextLine();
                if (qtd > Produto.getEstoqueIni()) {
                    System.out.println("Estoque insuficiente");
                    return;
                }
                Produto.setEstoqueIni(Produto.getEstoqueIni() - qtd);
                Carrinhos[iCarrinho][0] = Produto.getNome();
                Carrinhos[iCarrinho][1] = String.valueOf(qtd);
                Carrinhos[iCarrinho][2] = String.valueOf(Produto.getPreco());
                iCarrinho++;
                System.out.println("Produto adicionado ao carrinho");
                break;
            }
        }
        if (!encontrado) {
            System.out.println("Produto não encontrado");
        }
    }

    public static void ExibirProdutos() {
        System.out.println("Produtos Cadastrados:");
        for (Produto Produto : produtos) {
            System.out.println(Produto);
        }
    }

    public static void CadastrarProduto() {
        System.out.print("Digite o nome do produto: ");
        String nome = scan.nextLine();
        if (NomeExiste(nome)) {
            System.out.println("Produto já cadastrado");
            return;
        }

        System.out.print("Digite o preço do produto: ");
        double preco = scan.nextDouble();
        scan.nextLine();

        System.out.print("Digite o estoque inicial: ");
        int estoqueini = scan.nextInt();
        scan.nextLine();

        produtos.add(new Produto(nome, preco, estoqueini));
        System.out.println("Produto cadastrado com sucesso!");
    }

    public static boolean NomeExiste(String nome) {
        for (Produto Produto : produtos) {
            if (Produto.getNome().equalsIgnoreCase(nome)) {
                return true;
            }
        }
        return false;
    }
}
