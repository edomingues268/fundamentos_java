import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        int opcao;
        Scanner teclado = new Scanner(System.in);
        do {
            System.out.println("Digite a operação:");
            System.out.println("1 - calcular bonus");
            System.out.println("2 - sair do sistema");
            opcao = teclado.nextInt();

            teclado.nextLine();

            switch (opcao) {
                case 1:
                    operacao1();
                    break;
                case 2:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Operação invalida");
            }
        } while (opcao != 2);

    }

    public static void operacao1() {
        String nomeFuncionario;
        double bonus;
        int anosDeEmpresa;
        Scanner teclado = new Scanner(System.in);
        
        

        System.out.println("Digite o nome do funcionario: ");
        nomeFuncionario = teclado.nextLine();

        System.out.println("Quantos anos de empresa tem esse funcionario?");
        anosDeEmpresa = teclado.nextInt();

        bonus = calcularPremio(anosDeEmpresa);

        if (nomeFuncionario.equals("Gerente")) {
            bonus = bonus + 1000;
        }

        System.out.println("Bonus de R$" + bonus);

    }

    public static double calcularPremio(int anosTrabalhados) {
        return anosTrabalhados * 200;
    }

}