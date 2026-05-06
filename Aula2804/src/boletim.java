public class boletim {
    public static void main(String[] args) {

        exibirBoletim("Mauricio", 9.0, 5.5);
        exibirBoletim("Gustavo", 10, 8.5);
        exibirBoletim("Ariel", 8.0, 7.0);

    }

    public static void exibirBoletim(String nome, double nota1, double nota2) {
        double mediaCalculada = (nota1 + nota2) / 2;
        System.out.println("O aluno |" + nome + "| ficou com a média |" + mediaCalculada + "|");
    }
}
