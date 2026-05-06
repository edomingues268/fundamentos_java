import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        double peso; 
        double altura;
        double imc;
        
        Scanner teclado = new Scanner(System.in);

        System.out.println("Insira o seu peso");
        peso = teclado.nextDouble();

        System.out.println("Digite a sua altura");
        altura = teclado.nextDouble();

        imc =  peso / Math.pow(altura, 2);
        System.out.println("O IMC é " + imc);
    
    }
}
