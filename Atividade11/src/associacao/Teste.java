package associacao;

public class Teste {
    public static void main(String[] args) {
        
        Professor profJoao = new Professor("João", "Matemática");
        Disciplina calculo = new Disciplina("Cálculo I");

        System.out.println("--- Estado Inicial ---");
        profJoao.lecionar();
        calculo.exibirInfo();
        
        System.out.println("\n--- Associando os objetos ---");
        
        calculo.setProfessor(profJoao);
        calculo.exibirInfo();
        
    }
}