package atividade16;

public abstract class Animal {
    protected String nome;

    public Animal(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public abstract String emitirSom();
}

abstract class Ave extends Animal {
    public Ave(String nome) {
        super(nome);
    }

    public abstract String voar();
}

abstract class Mamifero extends Animal {
    public Mamifero(String nome) {
        super(nome);
    }

    public String amamentar() {
        return "Este mamífero está amamentando.";
    }
}

class Papagaio extends Ave {
    public Papagaio(String nome) {
        super(nome);
    }

    @Override
    public String voar() {
        return "O papagaio está voando.";
    }

    @Override
    public String emitirSom() {
        return "Curuuu, curuuu!";
    }
}

class Cachorro extends Mamifero {
    private String tamanho;
    private String raca;

    public Cachorro(String nome, String tamanho, String raca) {
        super(nome);
        this.tamanho = tamanho;
        this.raca = raca;
    }

    public String getTamanho() {
        return tamanho;
    }

    public void setTamanho(String tamanho) {
        this.tamanho = tamanho;
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    @Override
    public String amamentar() {
        return "A cachorra está amamentando seus filhotes.";
    }

    @Override
    public String emitirSom() {
        return "Au au!";
    }
}

class Gato extends Mamifero {
    private String raca;

    public Gato(String nome, String raca) {
        super(nome);
        this.raca = raca;
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }
    
    @Override
    public String amamentar() {
        return "A gata está amamentando seus filhotes.";
    }

    @Override
    public String emitirSom() {
        return "Miau!";
    }
}

class Main {
    public static void main(String[] args) {
        Papagaio louro = new Papagaio("Louro José");
        Cachorro rex = new Cachorro("Rex", "Médio", "Vira-lata");
        Gato garfield = new Gato("Garfield", "Persa");

        System.out.println("--- Papagaio ---");
        System.out.println("Nome: " + louro.getNome());
        System.out.println("Som: " + louro.emitirSom());
        System.out.println("Ação: " + louro.voar());

        System.out.println("\n--- Cachorro ---");
        System.out.println("Nome: " + rex.getNome());
        System.out.println("Raça: " + rex.getRaca());
        System.out.println("Som: " + rex.emitirSom());
        System.out.println("Ação: " + rex.amamentar());

        System.out.println("\n--- Gato ---");
        System.out.println("Nome: " + garfield.getNome());
        System.out.println("Raça: " + garfield.getRaca());
        System.out.println("Som: " + garfield.emitirSom());
        System.out.println("Ação: " + garfield.amamentar());
    }
}