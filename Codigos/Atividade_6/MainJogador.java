import java.util.Scanner;

public class MainJogador {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Jogador jogador; // polimorfismo

        System.out.println("Você quer cadastrar um Atacante ou um Goleiro? (atacante/goleiro): ");
        String tipo = scanner.nextLine().toLowerCase();

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("Idade: ");
        int idade = scanner.nextInt();
        scanner.nextLine(); // limpar buffer

        System.out.print("Nacionalidade: ");
        String nacionalidade = scanner.nextLine();

        if (tipo.equals("atacante")) {
            Atacante atacante = new Atacante();
            atacante.nome = nome;
            atacante.idade = idade;
            atacante.nacionalidade = nacionalidade;

            System.out.print("Número de gols marcados: ");
            int gols = scanner.nextInt();
            atacante.setGolsMarcados(gols);

            jogador = atacante; // polimorfismo

        } else if (tipo.equals("goleiro")) {
            Goleiro goleiro = new Goleiro();
            goleiro.nome = nome;
            goleiro.idade = idade;
            goleiro.nacionalidade = nacionalidade;

            System.out.print("Número de defesas realizadas: ");
            int defesas = scanner.nextInt();
            goleiro.setDefesasRealizadas(defesas);

            jogador = goleiro; // polimorfismo

        } else {
            System.out.println("Tipo inválido!");
            scanner.close();
            return;
        }

        System.out.println("\n--- Informações do Jogador ---");
        jogador.exibirInfo(); // chamada polimórfica

        scanner.close();
    }
}