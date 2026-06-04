package sistema;

import dominio.Livro;
import dominio.Usuario;
import estruturas.Fila;
import estruturas.NossoHash;

public class GestorEmprestimos {

    // Chave = ISBN do livro; Valor = fila de usuários aguardando
    private NossoHash<String, Fila<Usuario>> filas;
    // Referência ao catálogo para localizar o livro pelo ISBN
    private Catalogo catalogo;

    public GestorEmprestimos(Catalogo catalogo) {
        this.filas    = new NossoHash<>();
        this.catalogo = catalogo;
    }

    // Garante que a fila do livro existe na tabela hash
    private Fila<Usuario> obterFila(String isbn) {
        if (!filas.containsKey(isbn)) {
            filas.put(isbn, new Fila<>());
        }
        return filas.get(isbn);
    }

    public void solicitarEmprestimo(String isbn, Usuario u) {
        Livro livro = catalogo.buscar(isbn);
        if (livro == null) {
            System.out.println("  Livro com ISBN " + isbn + " nao encontrado no catalogo.");
            return;
        }
        if (livro.isDisponivel()) {
            livro.setDisponivel(false);
            System.out.println("  Emprestimo realizado: " + livro.getTitulo() + " -> " + u.getNome());
        } else {
            Fila<Usuario> fila = obterFila(isbn);
            fila.enfileira(u);
            System.out.println("  Livro indisponivel. " + u.getNome() +
                               " adicionado a fila de espera (posicao " + fila.tamanho() + ").");
        }
    }

    public void devolverLivro(String isbn) {
        Livro livro = catalogo.buscar(isbn);
        if (livro == null) {
            System.out.println("  Livro com ISBN " + isbn + " nao encontrado no catalogo.");
            return;
        }
        livro.setDisponivel(true);
        System.out.println("  Livro devolvido: " + livro.getTitulo());

        Fila<Usuario> fila = obterFila(isbn);
        if (!fila.filaVazia()) {
            Usuario proximo = fila.desenfileira();
            livro.setDisponivel(false);
            System.out.println("  Emprestimo automatico para proximo da fila: " + proximo.getNome());
        } else {
            System.out.println("  Nenhum usuario na fila de espera. Livro disponivel.");
        }
    }

    public void listarFilaDeEspera(String isbn) {
        Fila<Usuario> fila = obterFila(isbn);
        System.out.println("  Fila de espera para ISBN " + isbn + ": " + fila);
    }
}
