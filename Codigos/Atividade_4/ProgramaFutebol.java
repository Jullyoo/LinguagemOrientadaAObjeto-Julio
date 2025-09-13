class Jogador {
    String nome;
    int idade;
    String nacionalidade;
    String clube;

    public Jogador(String nome, int idade, String nacionalidade, String clube) {
        this.nome = nome;
        this.idade = idade;
        this.nacionalidade = nacionalidade;
        this.clube = clube;
    }

    public void imprimirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Nacionalidade: " + nacionalidade);
        System.out.println("Clube: " + clube);
    }
}

class Atacante extends Jogador {
    int gols;

    public Atacante(String nome, int idade, String nacionalidade, String clube, int gols) {
        super(nome, idade, nacionalidade, clube);
        this.gols = gols;
    }

    @Override
    public void imprimirDados() {
        super.imprimirDados();
        System.out.println("Gols marcados: " + gols);
    }
}

class Zagueiro extends Jogador {
    int desarmes;

    public Zagueiro(String nome, int idade, String nacionalidade, String clube, int desarmes) {
        super(nome, idade, nacionalidade, clube);
        this.desarmes = desarmes;
    }

    @Override
    public void imprimirDados() {
        super.imprimirDados();
        System.out.println("Desarmes: " + desarmes);
    }
}

class Goleiro extends Jogador {
    int defesas;

    public Goleiro(String nome, int idade, String nacionalidade, String clube, int defesas) {
        super(nome, idade, nacionalidade, clube);
        this.defesas = defesas;
    }

    @Override
    public void imprimirDados() {
        super.imprimirDados();
        System.out.println("Defesas: " + defesas);
    }
}

class MeioCampo extends Jogador {
    int assistencias;

    public MeioCampo(String nome, int idade, String nacionalidade, String clube, int assistencias) {
        super(nome, idade, nacionalidade, clube);
        this.assistencias = assistencias;
    }

    @Override
    public void imprimirDados() {
        super.imprimirDados();
        System.out.println("Assistências: " + assistencias);
    }
}

public class ProgramaFutebol {
    public static void main(String[] args) {
        Atacante atacante = new Atacante("Neymar Jr", 32, "Brasileiro", "Al-Hilal", 400);
        Zagueiro zagueiro = new Zagueiro("Thiago Silva", 40, "Brasileiro", "Chelsea", 300);
        Goleiro goleiro = new Goleiro("Alisson Becker", 32, "Brasileiro", "Liverpool", 500);
        MeioCampo meio = new MeioCampo("De Bruyne", 34, "Belga", "Manchester City", 250);

        System.out.println("=== Dados do Atacante ===");
        atacante.imprimirDados();

        System.out.println("\n=== Dados do Zagueiro ===");
        zagueiro.imprimirDados();

        System.out.println("\n=== Dados do Goleiro ===");
        goleiro.imprimirDados();

        System.out.println("\n=== Dados do Meio-Campo ===");
        meio.imprimirDados();
    }
}