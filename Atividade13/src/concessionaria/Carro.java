package concessionaria;

public class Carro extends Veiculo {
    // Atributos privados específicos de Carro
    private int numeroDePortas;
    private String tipoCombustivel;

    // Construtor da subclasse
    public Carro(String marca, String modelo, int anoFabricacao, int numeroDePortas, String tipoCombustivel) {
        // Chama o construtor da superclasse (Veiculo)
        super(marca, modelo, anoFabricacao);
        this.numeroDePortas = numeroDePortas;
        this.tipoCombustivel = tipoCombustivel;
    }

    // Sobrescrita do método genérico da superclasse
    @Override
    public void exibirDetalhes() {
        System.out.println("--- Detalhes do Carro ---");
        super.exibirDetalhes(); // Chama o método original da superclasse
        System.out.println("Número de Portas: " + this.numeroDePortas);
        System.out.println("Tipo de Combustível: " + this.tipoCombustivel);
    }

    // 3 Métodos sobrecarregados (mesmo nome, assinaturas diferentes)
    public void realizarManutencao() {
        System.out.println("Realizando manutenção geral do carro.");
    }

    public void realizarManutencao(String peca) {
        System.out.println("Realizando manutenção específica da peça: " + peca);
    }

    public void realizarManutencao(String peca, double custo) {
        System.out.println("Realizando manutenção da peça '" + peca + "' com custo de R$ " + custo);
    }

    // Getters e Setters
    public int getNumeroDePortas() {
        return numeroDePortas;
    }

    public void setNumeroDePortas(int numeroDePortas) {
        this.numeroDePortas = numeroDePortas;
    }

    public String getTipoCombustivel() {
        return tipoCombustivel;
    }

    public void setTipoCombustivel(String tipoCombustivel) {
        this.tipoCombustivel = tipoCombustivel;
    }
}