public class Jogador {

    private String nome;
    private int idade;
    private String posicao;      
    private String clube;
    private int golsMarcados;

    
    public Jogador(String nome, int idade, String posicao, String clube, int golsMarcados) {
        this.nome = nome;
        this.idade = idade;
        this.posicao = posicao;
        this.clube = clube;
        this.golsMarcados = golsMarcados;
    }

   
    @Override
    public String toString() {
        return "Jogador {" +
                "nome='" + nome + '\'' +
                ", idade=" + idade +
                ", posicao='" + posicao + '\'' +
                ", clube='" + clube + '\'' +
                ", golsMarcados=" + golsMarcados +
                '}';
    }

   
    public static void main(String[] args) {
        Jogador j1 = new Jogador("Neymar Jr", 32, "Atacante", "Santos", 450);
        Jogador j2 = new Jogador("Casemiro", 33, "Meio-Campo", "Manchester United", 65);
        Jogador j3 = new Jogador("Cucurella", 27, "Zagueiro", "Chelsea", 30);
        Jogador j4 = new Jogador("Alisson Becker", 32, "Goleiro", "Liverpool", 0);
        Jogador j5 = new Jogador("Vinícius Jr", 25, "Atacante", "Real Madrid",170);
        
        System.out.println(j1.toString());
        System.out.println(j2.toString());
        System.out.println(j3.toString());
        System.out.println(j4.toString());
        System.out.println(j5.toString());
    }
}