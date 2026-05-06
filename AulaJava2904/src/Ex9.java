import java.util.Scanner;

public class Ex9 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String nome;
        double n1;
        double n2;

        System.out.println("Digite o nome do aluno: ");
        nome = teclado.nextLine();

        System.out.println("Digite a nota 1 do aluno:");
        n1 = teclado.nextDouble();

        System.out.println("Digite a nota 2 do aluno:");
        n2 = teclado.nextDouble();

        avaliarAluno(nome, n1, n2);

        teclado.close();

    }

    public static void avaliarAluno(String nome, double nota1, double nota2) {
        double media = (nota1 + nota2) / 2;

        if (media >= 7) {
            System.out.println("O aluno |" + nome + "| foi APROVADO com media |" + media + "|");
        } else {
            System.out.println("O aluno |" + nome + "| foi REPROVADO com media |" + media + "|");
        }
    }

}
