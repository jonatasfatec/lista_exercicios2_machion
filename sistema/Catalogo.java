package sistema;

import dominio.Livro;
import estruturas.NossoHash;

public class Catalogo {

    private NossoHash<String, Livro> hash;

    public Catalogo() {
        this.hash = new NossoHash<>();
    }

    public void cadastrar(Livro livro) {
        hash.put(livro.getIsbn(), livro);
    }

    public Livro buscar(String isbn) {
        return hash.get(isbn);
    }

    public boolean existe(String isbn) {
        return hash.containsKey(isbn);
    }

    public void exibirCatalogo() {
        System.out.println("=== Catalogo (Hash) ===");
        hash.exibeMap();
    }
}
