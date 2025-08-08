package academico;

public class Professor extends Pessoa {
    private String departamento;
    private double salario;

    public Professor() {
        super();
    }

    public Professor(String nome, String cpf, String dataNascimento, String departamento, double salario) {
        super(nome, cpf, dataNascimento);
        this.departamento = departamento;
        this.salario = salario;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public void exibir() {
        System.out.println("--- Dados do Professor ---");
        System.out.println("Nome: " + getNome());
        System.out.println("CPF: " + getCpf());
        System.out.println("Data de Nascimento: " + getDataNascimento());
        System.out.println("Departamento: " + getDepartamento());
        System.out.println("Salário: R$ " + String.format("%.2f", getSalario()));
        System.out.println("--------------------------\n");
    }
}