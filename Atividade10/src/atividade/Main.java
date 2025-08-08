package atividade;

public class Main {
	public static void main(String[] args) {
		Equipamento equipamento1 = new Equipamento(0,"amarela","titânio");
		Equipamento equipamento2 = new Equipamento(0,"marrom","madeira");
		Equipamento equipamento3 = new Equipamento(1,"marrom","bronze");
		Jogo jogo = new Jogo("Jogo");
		jogo.criarPersonagem("Kvothe", equipamento2);
		jogo.criarPersonagem("Roberto", equipamento1);
		jogo.criarPersonagem("Cláudia", equipamento3);
		jogo.exibirPersonagens();
	}
}
