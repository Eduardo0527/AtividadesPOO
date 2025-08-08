package concessionaria;

public class Main {
    public static void main(String[] args) {
        Carro meuCarro = new Carro("Fiat", "Pulse", 2024, 4, "Flex");

        meuCarro.exibirDetalhes();

        System.out.println("\n... Chamando métodos sobrecarregados do Carro ...");
       
        meuCarro.realizarManutencao();
        meuCarro.realizarManutencao("freios");
        meuCarro.realizarManutencao("troca de óleo", 250.00);

        System.out.println("\n==============================================\n");

        Moto minhaMoto = new Moto("Honda", "CB 300F", 2025, 300, true);


        minhaMoto.exibirDetalhes();

        System.out.println("\n... Chamando métodos sobrecarregados da Moto ...");
        minhaMoto.acelerar();
        minhaMoto.acelerar(100);
        minhaMoto.acelerar(140, true);
    }
}