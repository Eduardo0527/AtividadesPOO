package associacao;

public class Professor {

    private String nome;
    private String especialidade;

    public Professor(String nome, String especialidade) {
        this.nome = nome;
        this.especialidade = especialidade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void lecionar() {
        System.out.println("O professor " + this.nome + " especialista em " + this.especialidade +  " está lecionando.");
    }
}