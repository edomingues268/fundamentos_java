import java.util.Scanner;

public class parouimpar {
    public static void main(String[] args) {

        int usuario;
    
        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite o numero: ");
        usuario = teclado.nextInt();


        if (usuario % 2 == 0) {
            System.out.println("Par");
        } else{ 
            System.out.println("Impar");

    
         }

    }
}
