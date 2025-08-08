package atividade;
import java.util.ArrayList;

public class Jogo {
	String nome;
	ArrayList<Personagem> personagens = new ArrayList<Personagem>();
	public Jogo(String nome) {
		this.nome = nome;
	}
	void criarPersonagem(String nome, Equipamento equipamento) {
		Personagem novoPersonagem = new Personagem(nome,equipamento);
		this.personagens.add(novoPersonagem);
	}
	void exibirPersonagens() {
		for(int i = 0; i < this.personagens.size(); i++) {
			this.personagens.get(i).descrever();
		}
	}
	
}
