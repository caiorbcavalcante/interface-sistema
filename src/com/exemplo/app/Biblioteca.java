package src.com.exemplo.app;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class Biblioteca {

    private List<ItemDoAcervo> acervo;
    private List<Usuario> listaDeUsuarios;
    private List<Emprestimo> registrosDeEmprestimos;

    public Biblioteca() {
        this.acervo = new ArrayList<>();
        this.listaDeUsuarios = new ArrayList<>();
        this.registrosDeEmprestimos = new ArrayList<>();
    }

    public void realizarEmprestimo(String idUsuario, String titulo) {
        Usuario usuarioDoEmprestimo = pesquisarUsuarioPorId(idUsuario);
        if(usuarioDoEmprestimo == null) {
            System.out.println("Erro: usuário não cadastrado.");
            return;
        }
        ItemDoAcervo itemDoEmprestimo = pesquisarItemPorTitulo(titulo);
        if(itemDoEmprestimo == null) {
            System.out.println("Erro: item não cadastrado.");
            return;
        }

        if (itemDoEmprestimo instanceof Reservavel) {
            boolean estaReservado = false;
            if (itemDoEmprestimo instanceof Livro) {
                estaReservado = ((Livro) itemDoEmprestimo).isReservado();
            } else if (itemDoEmprestimo instanceof DVD) {
                estaReservado = ((DVD) itemDoEmprestimo).isReservado();
            }

            if (estaReservado) {
                System.out.println("Erro: o item está reservado.");
                return;
            }
        }

        if(itemDoEmprestimo.getStatus() == StatusLivro.EMPRESTADO) {
            System.out.println("Erro: item já emprestado.");
            return;
        }

        itemDoEmprestimo.setStatus(StatusLivro.EMPRESTADO);
        LocalDate dataEmprestimo = LocalDate.now();
        LocalDate dataDevolucaoPrevista = dataEmprestimo.plusDays(itemDoEmprestimo.getPrazo());
        Emprestimo emprestimo = new Emprestimo(itemDoEmprestimo, usuarioDoEmprestimo, dataEmprestimo, dataDevolucaoPrevista);
        registrosDeEmprestimos.add(emprestimo);
        System.out.println("Emprestimo realizado com sucesso!");
    }

    public Emprestimo buscarEmprestimoAtivoPorItem(ItemDoAcervo item) {
        for (Emprestimo emprestimo : registrosDeEmprestimos) {
            if(emprestimo.getItem().getTitulo().equalsIgnoreCase(item.getTitulo())) {
                if(emprestimo.getDataDevolucaoReal() == null) {
                    return emprestimo;
                }
            }
        }
        return null;
    }

    public void realizarDevolucao(String titulo) {
        ItemDoAcervo item = pesquisarItemPorTitulo(titulo);
        if(item == null) {
            System.out.println("Erro: esse item não está cadastrado.");
            return;
        }
        Emprestimo emprestimo = buscarEmprestimoAtivoPorItem(item);
        if(emprestimo == null) {
            System.out.println("Erro: esse emprestimo não existe.");
            return;
        }
        LocalDate hoje = LocalDate.now();
        long dias = ChronoUnit.DAYS.between(emprestimo.getDataDevolucaoPrevista(), hoje);

        if(dias > 0) {
            double multa = dias * item.getValorMultaPorDia();
            System.out.println("Item devolvido. Você precisa pagar uma multa de R$" + multa);
        } else {
            System.out.println("Item devolvido.");
        }
        emprestimo.getItem().setStatus(StatusLivro.DISPONIVEL);
        emprestimo.setDataDevolucaoReal(hoje);
    }

    public void imprimirDocumento(Imprimivel objeto) {
    System.out.println("********** DOCUMENTO DA BIBLIOTECA **********");
    System.out.println(objeto.formatarParaEtiqueta());
    System.out.println("*********************************************\n");
}

    public ItemDoAcervo pesquisarItemPorTitulo(String titulo) {
        for(ItemDoAcervo item : this.acervo) {
            if(item.getTitulo().equalsIgnoreCase(titulo)) {
                return item;
            }
        }
        return null;
    }

    public Usuario pesquisarUsuarioPorId(String id) {
        for(Usuario usuario : this.listaDeUsuarios) {
            if(usuario.getId().equals(id)) {
                return usuario;
            }
        }
        return null;
    }

    public void listarAcervo() {
        System.out.println("Items no Acervo");
        for (var item : acervo) {
            System.out.println(item);
        }
    }

    public void cadastrarItem(ItemDoAcervo item) {
        if (item instanceof Validavel) {
            if (!((Validavel) item).validar()) {
                System.out.println("Erro: Item inválido (Título vazio ou ISBN fora do padrão).");
                return;
            }
        }
        this.acervo.add(item);
        System.out.println("O item " + item.getTitulo() + " foi cadastrado.");
    }

    public void cadastrarUsuario(Usuario usuario) {
        if (!usuario.validar()) {
            System.out.println("Erro: Usuário inválido (Nome deve ter mais de 3 caracteres).");
            return;
        }
        this.listaDeUsuarios.add(usuario);
        System.out.println("O usuário " + usuario.getNome() + " foi cadastrado.");
    }

   public static void main(String[] args) {

    Livro livroComoProgramar = new Livro(
            "Programação Orientada a Objetos",
            "Robert Martin",
            2009,
            "9780132350884"
    );

    Livro livroMemoria = new Livro(
            "O Senhor dos Anéis",
            "J. R. R. Tolkien",
            1954,
            "9780261102385"
    );

    Usuario meuUsuario = new Aluno("Carlos", "456");

    Biblioteca minhaBiblioteca = new Biblioteca();

    Revista revistaVeja = new Revista(
            "Revista Ciência Hoje",
            2022,
            45
    );

    minhaBiblioteca.cadastrarItem(revistaVeja);
    minhaBiblioteca.cadastrarItem(livroComoProgramar);
    minhaBiblioteca.cadastrarItem(livroMemoria);
    minhaBiblioteca.cadastrarUsuario(meuUsuario);

    minhaBiblioteca.listarAcervo();
    minhaBiblioteca.realizarEmprestimo("456", "Revista Ciência Hoje");
    minhaBiblioteca.listarAcervo();

    minhaBiblioteca.realizarDevolucao("Revista Ciência Hoje");
    minhaBiblioteca.listarAcervo();

    System.out.println();

    System.out.println(livroMemoria.getPrazo());
    System.out.println(revistaVeja.getPrazo());

    Livro livroJava = new Livro(
            "Estruturas de Dados",
            "Mark Allen Weiss",
            2013,
            "9780133004058"
    );

    Aluno aluno = new Aluno("Marina", "20262015");

    minhaBiblioteca.cadastrarItem(livroJava);
    minhaBiblioteca.cadastrarUsuario(aluno);

    System.out.println("Gerando etiquetas...\n");

    minhaBiblioteca.imprimirDocumento(livroJava);
    minhaBiblioteca.imprimirDocumento(aluno);
}



}