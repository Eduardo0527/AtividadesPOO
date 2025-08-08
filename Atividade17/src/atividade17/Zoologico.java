package atividade17;

public class Zoologico {
    public static void main(String[] args) {
        Cachorro cachorro = new Cachorro();
        cachorro.setNome("Buddy");
        cachorro.setRaca("Golden Retriever");
        cachorro.setTamanho("Grande");

        System.out.println("--- Cachorro ---");
        System.out.println("Nome: " + cachorro.getNome());
        System.out.println("Raça: " + cachorro.getRaca());
        System.out.println("Tamanho: " + cachorro.getTamanho());
        System.out.println("Som: " + cachorro.emitirSom());
        System.out.println("Amamentação: " + cachorro.amamentar());
        cachorro.alimentar();
        cachorro.brincar();
        cachorro.levarPassear();
        cachorro.levarVeterinario();
        cachorro.chamarVeterinario();

        System.out.println("\n--- Papagaio ---");
        Papagaio papagaio = new Papagaio();
        papagaio.setNome("Loro");
        System.out.println("Nome: " + papagaio.getNome());
        System.out.println("Som: " + papagaio.emitirSom());
        System.out.println("Voo: " + papagaio.voar());
    }
}

interface AnimalDomesticado {
    void alimentar();
    void levarVeterinario();
    void chamarVeterinario();
}

interface AnimalEstimacao {
    void brincar();
    void levarPassear();
}

abstract class Animal {
    private String nome;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public abstract String emitirSom();
}

abstract class Ave extends Animal {
    public abstract String voar();
}

abstract class Mamifero extends Animal {
    public abstract String amamentar();
}

class Papagaio extends Ave {
    @Override
    public String voar() {
        return "Papagaio está voando.";
    }

    @Override
    public String emitirSom() {
        return "Loro quer biscoito!";
    }
}

class Cavalo extends Mamifero implements AnimalDomesticado {
    @Override
    public String amamentar() {
        return "Cavalo está amamentando.";
    }

    @Override
    public String emitirSom() {
        return "Cavalo está relinchando.";
    }

    @Override
    public void alimentar() {
        System.out.println("Alimentando o cavalo com feno.");
    }

    @Override
    public void levarVeterinario() {
        System.out.println("Levando o cavalo ao veterinário.");
    }

    @Override
    public void chamarVeterinario() {
        System.out.println("Chamando o veterinário para o cavalo.");
    }
}

class Gato extends Mamifero implements AnimalDomesticado, AnimalEstimacao {
    private String raca;

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    @Override
    public String amamentar() {
        return "Gato está amamentando.";
    }

    @Override
    public String emitirSom() {
        return "Miau!";
    }

    @Override
    public void alimentar() {
        System.out.println("Alimentando o gato com ração.");
    }

    @Override
    public void levarVeterinario() {
        System.out.println("Levando o gato ao veterinário.");
    }

    @Override
    public void chamarVeterinario() {
        System.out.println("Chamando o veterinário para o gato.");
    }

    @Override
    public void brincar() {
        System.out.println("Gato está brincando com um novelo de lã.");
    }

    @Override
    public void levarPassear() {
        System.out.println("Gato não gosta de passear.");
    }
}

class Cachorro extends Mamifero implements AnimalDomesticado, AnimalEstimacao {
    private String tamanho;
    private String raca;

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
        return "Cachorro está amamentando.";
    }

    @Override
    public String emitirSom() {
        return "Au au!";
    }

    @Override
    public void alimentar() {
        System.out.println("Alimentando o cachorro com ração.");
    }

    @Override
    public void levarVeterinario() {
        System.out.println("Levando o cachorro ao veterinário.");
    }

    @Override
    public void chamarVeterinario() {
        System.out.println("Chamando o veterinário para o cachorro.");
    }

    @Override
    public void brincar() {
        System.out.println("Cachorro está brincando de buscar a bolinha.");
    }

    @Override
    public void levarPassear() {
        System.out.println("Levando o cachorro para passear.");
    }
}