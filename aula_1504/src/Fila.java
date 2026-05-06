import java.util.Scanner;

public class Fila {
    public static void main(String[] args) {

        int idade;
        String gestante;
        String pcd;

        Scanner teclado = new Scanner(System.in);

        System.out.println("Qual a sua idade?");
        idade = teclado.nextInt();

        teclado.nextLine();

        System.out.println("Você é gestante ? (sim/nao)");
        gestante = teclado.nextLine();

        System.out.println("Você é PCD? (sim/nao");
        pcd = teclado.nextLine();


        if (idade >= 65 || gestante.equals("sim") || pcd.equals("sim")) {
            System.out.println("Fila Prioritaria");
        } else System.out.println("Fila Comum");
    }
}
