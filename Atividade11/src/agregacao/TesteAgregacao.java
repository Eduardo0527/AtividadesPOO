package agregacao;

public class TesteAgregacao {
    public static void main(String[] args) {
        
        Jogador j1 = new Jogador("Neymar", "Atacante");
        Jogador j2 = new Jogador("Casemiro", "Volante");

        
        Time timeBrasil = new Time("Seleção Brasileira");
        
        
        timeBrasil.adicionaJogador(j1);
        timeBrasil.adicionaJogador(j2);
        
        System.out.println("--- Time e seus jogadores ---");
        timeBrasil.listarJogadores();
        
       
        timeBrasil = null;
        
        System.out.println("\n--- Time desfeito, mas jogadores ainda existem ---");
        j1.treinar();
        j2.treinar();
    }
}