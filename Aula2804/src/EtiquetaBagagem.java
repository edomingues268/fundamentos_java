public class EtiquetaBagagem {
    
    public static void gerarEtiqueta(String nomePassageiro, String destino) {
        System.out.println("bagagem de " + nomePassageiro + " destino: " + destino);
    }
    
    // Exemplo de uso:
    public static void main(String[] args) {
        gerarEtiqueta("João Silva", "São Paulo");
        gerarEtiqueta("Maria Santos", "Rio de Janeiro");
    }
}