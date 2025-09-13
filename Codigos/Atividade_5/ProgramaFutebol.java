import java.util.Scanner;

class Jogador {
    String nome;
    int idade;
    String nacionalidade;
    String clube;
    int numeroCamisa;

    public Jogador() {}

    public void lerDadosJogador(Scanner sc) {
        System.out.print("Nome: ");
        this.nome = sc.nextLine();
        System.out.print("Idade: ");
        this.idade = Integer.parseInt(sc.nextLine());
        System.out.print("Nacionalidade: ");
        this.nacionalidade = sc.nextLine();
        System.out.print("Clube: ");
        this.clube = sc.nextLine();
        System.out.print("Número da Camisa: ");
        this.numeroCamisa = Integer.parseInt(sc.nextLine());
    }

    public void imprimirDadosJogador() {
        System.out.println("----- Dados do Jogador -----");
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Nacionalidade: " + nacionalidade);
        System.out.println("Clube: " + clube);
        System.out.println("Número da Camisa: " + numeroCamisa);
    }
}

class Atacante extends Jogador {
    int golsMarcados;
    int assistencias;

    public void lerDadosAtacante(Scanner sc) {
        System.out.print("Gols Marcados: ");
        this.golsMarcados = Integer.parseInt(sc.nextLine());
        System.out.print("Assistências: ");
        this.assistencias = Integer.parseInt(sc.nextLine());
    }

    public void imprimirDadosAtacante() {
        System.out.println("----- Dados do Atacante -----");
        System.out.println("Gols Marcados: " + golsMarcados);
        System.out.println("Assistências: " + assistencias);
    }
}

class Goleiro extends Jogador {
    int defesasRealizadas;
    int golsSofridos;

    public void lerDadosGoleiro(Scanner sc) {
        System.out.print("Defesas Realizadas: ");
        this.defesasRealizadas = Integer.parseInt(sc.nextLine());
        System.out.print("Gols Sofridos: ");
        this.golsSofridos = Integer.parseInt(sc.nextLine());
    }

    public void imprimirDadosGoleiro() {
        System.out.println("----- Dados do Goleiro -----");
        System.out.println("Defesas Realizadas: " + defesasRealizadas);
        System.out.println("Gols Sofridos: " + golsSofridos);
    }
}

public class ProgramaFutebol {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Atacante atacante = new Atacante();
        System.out.println("=== Cadastro de Atacante ===");
        atacante.lerDadosJogador(sc);
        atacante.lerDadosAtacante(sc);

        System.out.println();
        atacante.imprimirDadosJogador();
        atacante.imprimirDadosAtacante();

        System.out.println();

        Goleiro goleiro = new Goleiro();
        System.out.println("=== Cadastro de Goleiro ===");
        goleiro.lerDadosJogador(sc);
        goleiro.lerDadosGoleiro(sc);

        System.out.println();
        goleiro.imprimirDadosJogador();
        goleiro.imprimirDadosGoleiro();

        sc.close();
    }
}