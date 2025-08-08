package composicao;

public class TesteComposicao {
    public static void main(String[] args) {
       
        Carro meuCarro = new Carro("Honda Civic");
        
        System.out.println("--- Carro criado ---");
        meuCarro.exibirInfo();
        
        System.out.println("\n--- Usando o carro ---");
        meuCarro.dirigir();
        
        
        meuCarro = null;
        
        
        System.out.println("\n--- Carro enviado para o 'ferro-velho' ---");
        System.out.println("Objeto carro e seu motor foram perdidos.");
    }
}