import dominio.Livro;
import dominio.Usuario;
import estruturas.Fila;
import estruturas.FilaVaziaException;
import sistema.Catalogo;
import sistema.GestorEmprestimos;

public class TesteEtapa2 {

    public static void main(String[] args) {

        System.out.println("=== Teste Etapa 2 - Fila Generica e Gestor de Emprestimos ===\n");

        // --- Teste da Fila generica isolada ---
        System.out.println("--- Fila<String> ---");
        Fila<String> fila = new Fila<>();
        fila.enfileira("Alice");
        fila.enfileira("Bob");
        fila.enfileira("Carlos");
        System.out.println("Fila: " + fila);
        System.out.println("Primeiro: " + fila.primeiro());
        System.out.println("Desenfileirando: " + fila.desenfileira());
        System.out.println("Fila apos remocao: " + fila);
        System.out.println("Tamanho: " + fila.tamanho());

        // Teste FilaVaziaException
        Fila<Integer> filaInt = new Fila<>();
        try {
            filaInt.desenfileira();
        } catch (FilaVaziaException e) {
            System.out.println("Excecao capturada corretamente: " + e.getMessage());
        }

        // --- Teste do GestorEmprestimos ---
        System.out.println("\n--- GestorEmprestimos ---");

        Catalogo catalogo = new Catalogo();
        Livro livro = new Livro("978-85-430-0067-8", "Estruturas de Dados", "Goodrich", 2013);
        catalogo.cadastrar(livro);

        GestorEmprestimos gestor = new GestorEmprestimos(catalogo);

        Usuario u1 = new Usuario(1001, "Ana Lima", "ana@uni.br");
        Usuario u2 = new Usuario(1002, "Bruno Souza", "bruno@uni.br");
        Usuario u3 = new Usuario(1003, "Carla Dias", "carla@uni.br");

        String isbn = "978-85-430-0067-8";

        System.out.println("\n1. Emprestimo para Ana (livro disponivel):");
        gestor.solicitarEmprestimo(isbn, u1);

        System.out.println("\n2. Tentativa de emprestimo para Bruno (livro indisponivel):");
        gestor.solicitarEmprestimo(isbn, u2);

        System.out.println("\n3. Tentativa de emprestimo para Carla (livro indisponivel):");
        gestor.solicitarEmprestimo(isbn, u3);

        System.out.println("\n4. Fila de espera atual:");
        gestor.listarFilaDeEspera(isbn);

        System.out.println("\n5. Devolucao (atende Bruno automaticamente):");
        gestor.devolverLivro(isbn);

        System.out.println("\n6. Fila de espera apos devolucao:");
        gestor.listarFilaDeEspera(isbn);

        System.out.println("\n7. Segunda devolucao (atende Carla automaticamente):");
        gestor.devolverLivro(isbn);

        System.out.println("\n8. Terceira devolucao (fila vazia):");
        gestor.devolverLivro(isbn);

        System.out.println("\n9. Fila de espera final:");
        gestor.listarFilaDeEspera(isbn);
    }
}
