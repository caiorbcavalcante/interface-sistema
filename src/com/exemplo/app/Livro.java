package src.com.exemplo.app;

public class Livro extends ItemDoAcervo implements Reservavel, Validavel {
    private String autor;
    private String isbn;
    private boolean reservado;

    public Livro(String titulo, String autor, int ano, String isbn) {
        super(titulo, ano);
        this.autor = autor;
        this.isbn = isbn;
        this.reservado = false;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public boolean isReservado() {
        return reservado;
    }

    @Override
    public boolean validar() {
        return getTitulo() != null && !getTitulo().isEmpty() && isbn != null && isbn.length() == 13;
    }

    @Override
    public String formatarParaEtiqueta() {
        return "ETIQUETA LIVRO - Título: " + getTitulo() + " | Autor: " + autor;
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
    public int getPrazo() {
        return 14;
    }

    @Override
    public double getValorMultaPorDia() {
        return 0.75;
    }

    @Override
    public String toString() {
        return "Livro '" + getTitulo() + "', de " + autor + " (" + getAno() + ") - ISBN: " + isbn + " - Status: " + getStatus() + (reservado ? " [RESERVADO]" : "");
    }
}