import dominio.Livro;
import estruturas.ListaDupla;

public class TesteEtapa1 {

    public static void main(String[] args) {

        ListaDupla lista = new ListaDupla();

        Livro l1 = new Livro("978-85-430-0067-8", "Estruturas de Dados", "Goodrich", 2013);
        Livro l2 = new Livro("978-85-7522-612-8", "Clean Code", "Martin", 2008);
        Livro l3 = new Livro("978-85-430-0001-2", "Algoritmos", "Cormen", 2012);
        Livro l4 = new Livro("978-00-000-0000-0", "Design Patterns", "GoF", 1994);

        System.out.println("=== Teste Etapa 1 - Lista Duplamente Encadeada ===\n");

        // Inserções
        lista.insereFim(l1);
        lista.insereFim(l2);
        lista.insereFim(l3);
        lista.insereInicio(l4); // Design Patterns vai para o inicio

        System.out.println("Lista apos insercoes (tamanho=" + lista.tamanho() + "):");
        lista.listarDoInicio();

        // Navegacao do fim
        System.out.println("\nListagem do fim ao inicio:");
        lista.listarDoFim();

        // Busca por ISBN
        System.out.println("\nBusca por ISBN '978-85-430-0067-8':");
        Livro encontrado = lista.buscarPorIsbn("978-85-430-0067-8");
        System.out.println("  " + (encontrado != null ? encontrado : "Nao encontrado"));

        System.out.println("\nBusca por ISBN inexistente '000-00-000-0000-0':");
        Livro naoAchado = lista.buscarPorIsbn("000-00-000-0000-0");
        System.out.println("  " + (naoAchado != null ? naoAchado : "Nao encontrado"));

        // Remocoes
        System.out.println("\nRemovendo primeiro: " + lista.removePrimeiro());
        System.out.println("Removendo ultimo:   " + lista.removeUltimo());
        System.out.println("\nLista apos remocoes (tamanho=" + lista.tamanho() + "):");
        lista.listarDoInicio();

        // Esvaziamento
        lista.removePrimeiro();
        lista.removePrimeiro();
        System.out.println("\nTentando remover de lista vazia: " + lista.removePrimeiro());
        System.out.println("Tamanho final: " + lista.tamanho());
    }
}
