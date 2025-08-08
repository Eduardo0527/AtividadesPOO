package concessionaria;

public class Moto extends Veiculo {

    private int cilindradas;
    private boolean partidaEletrica;

    public Moto(String marca, String modelo, int anoFabricacao, int cilindradas, boolean partidaEletrica) {
        
        super(marca, modelo, anoFabricacao);
        this.cilindradas = cilindradas;
        this.partidaEletrica = partidaEletrica;
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("--- Detalhes da Moto ---");
        super.exibirDetalhes(); // Chama o método original da superclasse
        System.out.println("Cilindradas: " + this.cilindradas + "cc");
        System.out.println("Possui Partida Elétrica? " + (this.partidaEletrica ? "Sim" : "Não"));
    }

    public void acelerar() {
        System.out.println("Acelerando a moto... Vrumm!");
    }

    public void acelerar(int velocidadeAlvo) {
        System.out.println("Acelerando até atingir " + velocidadeAlvo + " km/h.");
    }

    public void acelerar(int velocidadeAlvo, boolean modoEsportivo) {
        if (modoEsportivo) {
            System.out.println("ACELERANDO AGRESSIVAMENTE (MODO ESPORTIVO) para " + velocidadeAlvo + " km/h!");
        } else {
            acelerar(velocidadeAlvo); 
        }
    }

    public int getCilindradas() {
        return cilindradas;
    }

    public void setCilindradas(int cilindradas) {
        this.cilindradas = cilindradas;
    }

    public boolean isPartidaEletrica() {
        return partidaEletrica;
    }

    public void setPartidaEletrica(boolean partidaEletrica) {
        this.partidaEletrica = partidaEletrica;
    }
}