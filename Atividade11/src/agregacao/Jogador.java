package agregacao;

public class Jogador {
    
    private String nome;
    private String posicao;

    
    public Jogador(String nome, String posicao) {
        this.nome = nome;
        this.posicao = posicao;
    }

    public String getNome() {
        return nome;
    }

    public void treinar() {
        System.out.println("O jogador " + this.nome + " está treinando, ele joga de " + this.posicao);
    }
}