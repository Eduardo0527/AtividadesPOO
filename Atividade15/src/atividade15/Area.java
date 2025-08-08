package atividade15;

public class Area {

    public static final double PI = 3.14159;

    public static double quadrado(double lado) {
        return lado * lado;
    }

    public static double retangulo(double base, double altura) {
        return base * altura;
    }

    public static double triangulo(double base, double altura) {
        return (base * altura) / 2;
    }

    public static double circulo(double raio) {
        return PI * (raio * raio);
    }

    public static void main(String[] args) {
        System.out.println("Demonstração dos cálculos de área:");

        double areaDoQuadrado = Area.quadrado(5.0);
        System.out.println("Área do Quadrado (lado 5): " + areaDoQuadrado);

        double areaDoRetangulo = Area.retangulo(4.0, 6.0);
        System.out.println("Área do Retângulo (base 4, altura 6): " + areaDoRetangulo);

        double areaDoTriangulo = Area.triangulo(3.0, 8.0);
        System.out.println("Área do Triângulo (base 3, altura 8): " + areaDoTriangulo);

        double areaDoCirculo = Area.circulo(2.5);
        System.out.println("Área do Círculo (raio 2.5): " + areaDoCirculo);
    }
}