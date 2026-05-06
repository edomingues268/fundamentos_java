import java.util.Scanner;

public class restaurante {


    public static void main(String[] args) throws Exception {
        
        double valorconta;
        int numeroPessoas;
        int taxaServico;
        double valorFinal;
        double valorunitario; 

        Scanner teclado = new Scanner(System.in);
    
        System.out.println("Qual o valor da conta?");
        valorconta = teclado.nextDouble();
    
        System.out.println("Qual o numero de pessoas?");
        numeroPessoas = teclado.nextInt(); 
        
        System.out.println("Qual a porcentagem da taxa de serviço?");
        taxaServico = teclado.nextInt(); 

        valorFinal = (taxaServico * 100 / valorconta) + valorconta; 
        valorunitario = valorFinal / numeroPessoas; 
        
        System.out.println("O valor final por pessoa é de R$" + valorunitario);

  }      

}