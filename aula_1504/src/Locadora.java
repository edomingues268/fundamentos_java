import java.util.Scanner;

public class Locadora {
    public static void main(String[] args) {

        int idade;
        String cnhValida;

        Scanner teclado = new Scanner(System.in);
        System.out.println("Qual a sua idade?");
        idade = teclado.nextInt();

        teclado.nextInt();

        System.out.println("Você tem CNH valida?");
        cnhValida = teclado.nextLine();

        if (idade >= 21 && cnhValida.equals("sim")) {
            System.out.println("Você esta liberado para alugar o veiculo");
        } else {
            System.out.println("Você esta bloqueado");
        }

    }
}
