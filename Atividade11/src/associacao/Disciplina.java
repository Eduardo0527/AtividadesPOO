package associacao;

public class Disciplina {

    private String nome;
    private Professor professor; 

 
    public Disciplina(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }
    
    public Professor getProfessor(){
        return this.professor;
    }

    public void exibirInfo() {
        System.out.println("Disciplina: " + this.nome);
        if (this.professor != null) {
            System.out.println("Professor responsável: " + this.professor.getNome());
        } else {
            System.out.println("Sem professor atribuído.");
        }
    }
}