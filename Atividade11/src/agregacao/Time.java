package agregacao;

import java.util.ArrayList;
import java.util.List;

public class Time {
   
    private String nome;
    private List<Jogador> jogadores; 

   
    public Time(String nome) {
        this.nome = nome;
        this.jogadores = new ArrayList<>();
    }

    
    public void adicionaJogador(Jogador jogador) {
        this.jogadores.add(jogador);
    }

    public void listarJogadores() {
        System.out.println("--- Jogadores do Time: " + this.nome + " ---");
        for (Jogador j : this.jogadores) {
            System.out.println("- " + j.getNome());
        }
    }
}