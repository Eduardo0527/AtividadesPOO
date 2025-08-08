package privado2;

import privado1.Produto;

public class Main {
    public static void main(String[] args) {
        Produto notebook = new Produto();
        notebook.setNome("Notebook Gamer");
        notebook.setPreco(5000.00);
        notebook.setQuantidade(10);

        Cliente cliente1 = new Cliente();
        cliente1.setNome("João Silva");
        cliente1.setCpf("123.456.789-00");
        cliente1.setEmail("joao.silva@example.com");
    }
}