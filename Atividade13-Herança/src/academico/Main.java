package academico;

public class Main {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno("João da Silva", "111.222.333-44", "15/03/2005", "20230101", "Engenharia de Software");
        aluno1.exibir();

        Professor prof1 = new Professor();
        prof1.setNome("Maria Oliveira");
        prof1.setCpf("555.666.777-88");
        prof1.setDataNascimento("20/08/1985");
        prof1.setDepartamento("Departamento de Computação");
        prof1.setSalario(8500.00);
        prof1.exibir();
    }
}