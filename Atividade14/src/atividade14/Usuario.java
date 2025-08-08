package atividade14;

public class Usuario {

    private static int contador = 0;

    public Usuario() {
        Usuario.contador++;
    }

    public static int getContador() {
        return Usuario.contador;
    }

    public static void main(String[] args) {
        Usuario usuario1 = new Usuario();
        Usuario usuario2 = new Usuario();
        Usuario usuario3 = new Usuario();

        System.out.println("O número total de instâncias criadas é: " + Usuario.getContador());

        Usuario usuario4 = new Usuario();
        Usuario usuario5 = new Usuario();

        System.out.println("O novo número total de instâncias criadas é: " + Usuario.getContador());
    }
}