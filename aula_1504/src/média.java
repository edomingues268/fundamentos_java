import java.util.Scanner;

public class média {
    public static void main(String[] args) {

        double nota1;
        double nota2;
        double media;
        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite a nota 1:");
        nota1 = teclado.nextDouble();

        System.out.println("Digite a nota 2:");
        nota2 = teclado.nextDouble();

        media = (nota1 + nota2) / 2;

        if (media >= 9) {
            System.out.println("Parabéns, excelente desempenho!");
        }

        System.out.println("Sua média é " + media);

    }
}
