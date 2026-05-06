public class ParImpar {
    public static void main(String[] args) {
        boolean numeroPar = ePar(3);
        System.out.println(numeroPar);
    }


    public static boolean ePar(int numero) {

        if (numero % 2 == 0) {
            return true;
        } else {
            return false;
        }


    }
}


