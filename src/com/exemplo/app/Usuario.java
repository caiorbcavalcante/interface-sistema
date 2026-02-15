package src.com.exemplo.app;

public abstract class Usuario implements Imprimivel, Validavel {
    private String nome;
    private String id;

    public Usuario(String nome, String id) {
        this.nome = nome;
        this.id = id;
    }

    public String getNome() { return nome; }
    public String getId() { return id; }

    @Override
    public boolean validar() {
        return nome != null && nome.length() > 3;
    }
}