import java.util.Scanner;

public class Main3 {
    public static void main(String[] args){
        //Loja
        String nome;
        int qtde, pagto;
        float preco;
        //
        Scanner entrada = new Scanner(System.in);
        System.out.println("Digite o nome:");
        nome = entrada.nextLine();
        System.out.println("Digite a quantidade: ");
        qtde = entrada.nextInt();
        System.out.println("Digite o preço informado: ");
        preco = entrada.nextFloat();
        System.out.println("Informe a forma de pagamento: 1.Pix 2.Cartão 3.Boleto");
        pagto = entrada.nextInt();
        //
        float subtotal = preco*qtde;
        //
        float subtotalComDesconto = subtotal;
        if (subtotal >= 100 && subtotal <300){
            subtotalComDesconto = subtotal - subtotal*5/100;
        }
        else if (subtotal >= 300){
            subtotalComDesconto = subtotal-subtotal*10/100;
        }
        //alteração do preço por conta da forma de pagamento
        float totalFinal;
        switch (pagto) {
            case 1: totalFinal = subtotalComDesconto - subtotalComDesconto*2/100;
                break; //não entra nas opções abaixo
            case 2: totalFinal = subtotalComDesconto + subtotalComDesconto*1.5f/100;
                break;
            case 3: totalFinal = subtotalComDesconto;
                break;
            default: totalFinal = subtotalComDesconto;
        }
        System.out.println("Nome: " + nome + " Qtde: " + qtde + " Preço: " + preco + " Subtotal: " + subtotal + " Subtotal com Desconto: "
                + subtotalComDesconto + " Total Final: " + totalFinal);

    }
}
