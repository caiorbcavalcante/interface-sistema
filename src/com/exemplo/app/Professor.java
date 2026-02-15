package src.com.exemplo.app;

public class Professor extends Usuario {

    public Professor(String nome, String id) {
        super(nome, id);
    }

    @Override
    public String formatarParaEtiqueta() {
        return "CARTÃO DE ACESSO - Professor: " + getNome() + " | Registro: " + getId();
    }
}