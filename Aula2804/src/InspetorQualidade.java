import java.util.Scanner;

public class InspetorQualidade {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        String resposta;
        int aprovadas = 0;
        int reprovadas = 0;
        
        for(int i = 1; i <=10; i++) {
            System.out.println("A peça passou no teste?  (sim/nao)");
            resposta = teclado.nextLine(); 
            
          if (resposta.equals("sim")) {
            aprovadas = aprovadas +1;
          } else if (resposta.equals("nao")) {
            reprovadas = reprovadas +1;
          }


        }

        System.out.println("N Peças aprovadas: " + aprovadas);
        System.out.println("N Peças reprovadas: " + reprovadas);
        teclado.close();
    }
}
