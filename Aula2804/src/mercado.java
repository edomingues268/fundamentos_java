import java.util.Scanner;

public class mercado {

    public static void main(String[] args) {

        double somaTotal = 0;
        double valorProduto;
        Scanner teclado = new Scanner(System.in);

        do {

            System.out.println("Digite o valor do produto: ");
            valorProduto = teclado.nextDouble();

            if (valorProduto > 0) {
                somaTotal = somaTotal + valorProduto;

            }

        } while (valorProduto > 0);

        if (somaTotal > 200) {
            double desconto = somaTotal * 0.10;
            somaTotal = somaTotal - desconto;

        }
        System.out.printf("Valor total a ser pago: %.2f", somaTotal);
        teclado.close();

    }
}
