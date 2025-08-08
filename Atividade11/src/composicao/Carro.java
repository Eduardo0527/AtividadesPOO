package composicao;

public class Carro {
    
    private String modelo;
    private final Motor motor; 

    
    public Carro(String modelo) {
        this.modelo = modelo;
        this.motor = new Motor(150, 2.0);
    }

   
    public void dirigir() {
        System.out.println("Dirigindo o " + this.modelo);
        this.motor.ligar();
    }

    public void exibirInfo() {
        System.out.println("Modelo do Carro: " + this.modelo);
        System.out.println("Info do Motor: " + this.motor.getInfo());
    }
}