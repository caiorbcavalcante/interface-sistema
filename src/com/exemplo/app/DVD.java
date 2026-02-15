package src.com.exemplo.app;

public class DVD extends ItemDoAcervo implements Reservavel {
    private double duracao;
    private boolean reservado;

    public DVD(String titulo, int ano, double duracao) {
        super(titulo, ano);
        this.duracao = duracao;
        this.reservado = false;
    }

    public boolean isReservado() {
        return reservado;
    }

    @Override
    public void reservar() {
        this.reservado = true;
    }

    @Override
    public void cancelarReserva() {
        this.reservado = false;
    }

    @Override
    public String formatarParaEtiqueta() {
        return "ETIQUETA DVD - Título: " + getTitulo() + " | Duração: " + duracao + " min";
    }

    @Override
    public int getPrazo() {
        return 5;
    }

    @Override
    public double getValorMultaPorDia() {
        return 2.0;
    }

    @Override
    public String toString() {
        return "DVD '" + getTitulo() + "' (" + getAno() + ") - Status: " + getStatus() + (reservado ? " (RESERVADO)" : "");
    }
}