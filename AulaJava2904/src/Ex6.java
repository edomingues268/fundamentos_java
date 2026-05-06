public class Ex6 {
    public static void main(String[] args) {
        aplicarDesconto("TV", 2000);
        aplicarDesconto("Geladeira", 1500);
        
    }

    public static void aplicarDesconto(String nomeProduto, double precoOriginal){
        double desconto = precoOriginal * 0.3;
        double precoFinal = precoOriginal - desconto; 

        System.out.println("PROMOÇÃO!");
        System.out.println("O produto" + nomeProduto + "caiu de R$" + precoOriginal);
        System.out.println("para R$" + precoFinal);

    }


}
