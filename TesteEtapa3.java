import dominio.Livro;
import estruturas.NossoHash;
import sistema.Catalogo;

public class TesteEtapa3 {

    public static void main(String[] args) {

        System.out.println("=== Teste Etapa 3 - NossoHash e Catalogo ===\n");

        // --- Teste do NossoHash isolado ---
        System.out.println("--- NossoHash<String, Integer> ---");
        NossoHash<String, Integer> hash = new NossoHash<>();
        hash.put("alfa",  10);
        hash.put("beta",  20);
        hash.put("gama",  30);
        hash.put("delta", 40);

        System.out.println("get('beta')  = " + hash.get("beta"));
        System.out.println("get('delta') = " + hash.get("delta"));
        System.out.println("get('omega') = " + hash.get("omega")); // null

        System.out.println("containsKey('gama') = " + hash.containsKey("gama"));
        System.out.println("containsKey('eta')  = " + hash.containsKey("eta"));
        System.out.println("containsValue(20)   = " + hash.containsValue(20));
        System.out.println("containsValue(99)   = " + hash.containsValue(99));

        System.out.println("\nExibicao completa da tabela hash:");
        hash.exibeMap();

        // --- Teste do Catalogo ---
        System.out.println("\n--- Catalogo ---");
        Catalogo catalogo = new Catalogo();

        Livro l1 = new Livro("978-85-430-0067-8", "Estruturas de Dados", "Goodrich", 2013);
        Livro l2 = new Livro("978-85-7522-612-8", "Clean Code", "Martin", 2008);
        Livro l3 = new Livro("978-85-430-0001-2", "Algoritmos", "Cormen", 2012);

        catalogo.cadastrar(l1);
        catalogo.cadastrar(l2);
        catalogo.cadastrar(l3);

        System.out.println("Busca por '978-85-7522-612-8': " + catalogo.buscar("978-85-7522-612-8"));
        System.out.println("Busca por ISBN inexistente:    " + catalogo.buscar("000-00-000-0000-0"));
        System.out.println("existe('978-85-430-0001-2'):   " + catalogo.existe("978-85-430-0001-2"));
        System.out.println("existe('XXX'):                 " + catalogo.existe("XXX"));

        System.out.println();
        catalogo.exibirCatalogo();
    }
}
