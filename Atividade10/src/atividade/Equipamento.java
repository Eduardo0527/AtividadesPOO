package atividade;

public class Equipamento {
	int tipo;
	String cor;
	String material;
	public Equipamento(int tipo, String cor, String material) {
		this.tipo = tipo; //0 para arma e 1 para armadura
		this.cor = cor;
		this.material = material;
	}
	
	void descricao() {
		if(this.tipo == 0) {
			System.out.println("Essa arma é " + cor + " feita de " + material);
		}else {
			System.out.println("Essa armadura é " + cor + " feita de " + material);
		}
	}
	
}
