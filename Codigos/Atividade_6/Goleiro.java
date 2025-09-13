public class Goleiro extends Jogador {
    private int defesasRealizadas;

    public void setDefesasRealizadas(int defesasRealizadas) {
        this.defesasRealizadas = defesasRealizadas;
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Defesas Realizadas: " + defesasRealizadas);
    }
}