import java.util.Scanner;

public class scanner {
    
    public static void main(String[] args) throws Exception {

        String nome;
        int idade;
        double altura;
        String cidade;
        
        Scanner teclado = new Scanner(System.in);

        System.out.println("Qual o seu nome?");
        nome = teclado.nextLine();
        System.out.println("Olá, " + nome);

        System.out.println("Qual sua idade?");
        idade = teclado.nextInt();
        System.out.println("Voce tem " + idade + " anos");

        System.out.println("Qual sua altura?");
        altura = teclado.nextDouble();
        System.out.println("Voce tem " +  altura);

        teclado.nextLine();
 
        System.out.println("qual sua cidade?");
        cidade = teclado.nextLine();
        System.out.println("voce mora em " + cidade);
    }
}
