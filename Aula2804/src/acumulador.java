import java.util.Scanner;

public class acumulador {
    public static void main(String[] args) {

        double somaTotal = 0;
        double valor;
        Scanner teclado = new Scanner(System.in);

        for (int i = 1; i <= 2; i++) {
            System.out.println("Digite o valor do produto:");
            valor = teclado.nextDouble();

            somaTotal = somaTotal + valor;
        }

        System.out.printf("A soma total foi %.1f", somaTotal);
        teclado.close();

    }
}
