public class Atacante extends Jogador {
    private int golsMarcados;

    public void setGolsMarcados(int golsMarcados) {
        this.golsMarcados = golsMarcados;
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Gols Marcados: " + golsMarcados);
    }
}