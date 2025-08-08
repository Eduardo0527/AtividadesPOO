package atividade;

public class Personagem {
	String nome;
	Equipamento equipamento;
	
	public Personagem(String nome, Equipamento equipamento) {
		this.nome = nome;
		this.equipamento = equipamento;
	}
	
	void descrever() {
		if(equipamento.tipo == 0) {
			System.out.println(nome + " usa uma arma"  + " da cor " + equipamento.cor);
		}else {
			System.out.println(nome + " usa uma armadura" + " da cor " + equipamento.cor);
		}
	}
}
