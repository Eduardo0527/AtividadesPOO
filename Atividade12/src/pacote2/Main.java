package pacote2;

import pacote1.Carro;

public class Main {
    public static void main(String[] args) {
        Moto minhaMoto = new Moto();
        minhaMoto.modelo = "CBR 500R";
        minhaMoto.marca = "Honda";
        minhaMoto.cilindradas = 500;
        
        Carro meuCarro = new Carro();
        // As linhas abaixo resultariam em erro de compilação,
        // pois os atributos da classe Carro têm acesso default (padrão)
        // e não podem ser acessados de fora do pacote1.
        // meuCarro.modelo = "Corolla";
        // meuCarro.marca = "Toyota";
        // meuCarro.ano = 2023;
    }
}