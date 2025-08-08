package academico;

public class Aluno extends Pessoa {
    private String matricula;
    private String curso;

    public Aluno() {
        super();
    }

    public Aluno(String nome, String cpf, String dataNascimento, String matricula, String curso) {
        super(nome, cpf, dataNascimento);
        this.matricula = matricula;
        this.curso = curso;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public void exibir() {
        System.out.println("--- Dados do Aluno ---");
        System.out.println("Nome: " + getNome());
        System.out.println("CPF: " + getCpf());
        System.out.println("Data de Nascimento: " + getDataNascimento());
        System.out.println("Matrícula: " + getMatricula());
        System.out.println("Curso: " + getCurso());
        System.out.println("----------------------\n");
    }
}