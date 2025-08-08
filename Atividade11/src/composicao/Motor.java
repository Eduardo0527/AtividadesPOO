package composicao;

public class Motor {
    
    private int potencia;
    private double cilindrada;

    
    public Motor(int potencia, double cilindrada) {
        this.potencia = potencia;
        this.cilindrada = cilindrada;
    }

    
    public void ligar() {
        System.out.println("Motor ligado (" + this.potencia + "cv)");
    }

    public String getInfo() {
        return "Potência: " + this.potencia + "cv, Cilindrada: " + this.cilindrada + "L";
    }
}