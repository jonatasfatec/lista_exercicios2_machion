package sistema;

import dominio.Livro;
import dominio.Usuario;
import estruturas.ListaDupla;

import java.util.Scanner;

public class BibliotecaDigital {

    private ListaDupla    acervo;
    private Catalogo      catalogo;
    private GestorEmprestimos gestor;
    private Scanner       sc;

    public BibliotecaDigital() {
        this.catalogo = new Catalogo();
        this.acervo   = new ListaDupla();
        this.gestor   = new GestorEmprestimos(catalogo);
        this.sc       = new Scanner(System.in);
    }

    // ------------------------------------------------------------------ menu
    public void executar() {
        int opcao;
        do {
            exibeMenu();
            opcao = lerInt("Opcao: ");
            System.out.println();
            switch (opcao) {
                case 1 -> cadastrarLivro();
                case 2 -> buscarPorIsbn();
                case 3 -> listarInicio();
                case 4 -> listarFim();
                case 5 -> solicitarEmprestimo();
                case 6 -> devolverLivro();
                case 7 -> verFila();
                case 8 -> System.out.println("Encerrando o sistema. Ate logo!");
                default -> System.out.println("  Opcao invalida.");
            }
            System.out.println();
        } while (opcao != 8);
        sc.close();
    }

    private void exibeMenu() {
        System.out.println("========================================");
        System.out.println("       BIBLIOTECA DIGITAL - MENU        ");
        System.out.println("========================================");
        System.out.println("  1. Cadastrar livro");
        System.out.println("  2. Buscar livro por ISBN");
        System.out.println("  3. Listar acervo (inicio ao fim)");
        System.out.println("  4. Listar acervo (fim ao inicio)");
        System.out.println("  5. Solicitar emprestimo");
        System.out.println("  6. Devolver livro");
        System.out.println("  7. Ver fila de espera");
        System.out.println("  8. Sair");
        System.out.println("========================================");
    }

    // ---------------------------------------------------------------- opcoes
    private void cadastrarLivro() {
        System.out.println("--- Cadastrar Livro ---");
        String isbn   = lerString("ISBN: ");
        if (catalogo.existe(isbn)) {
            System.out.println("  Livro ja cadastrado com este ISBN.");
            return;
        }
        String titulo = lerString("Titulo: ");
        String autor  = lerString("Autor: ");
        int    ano    = lerInt("Ano de publicacao: ");
        Livro livro   = new Livro(isbn, titulo, autor, ano);
        catalogo.cadastrar(livro);
        acervo.insereFim(livro);
        System.out.println("  Livro cadastrado com sucesso: " + livro);
    }

    private void buscarPorIsbn() {
        System.out.println("--- Buscar Livro por ISBN ---");
        String isbn = lerString("ISBN: ");
        Livro livro = catalogo.buscar(isbn);
        if (livro == null) {
            System.out.println("  Livro nao encontrado.");
        } else {
            System.out.println("  Encontrado: " + livro);
        }
    }

    private void listarInicio() {
        System.out.println("--- Acervo (inicio ao fim) ---");
        acervo.listarDoInicio();
    }

    private void listarFim() {
        System.out.println("--- Acervo (fim ao inicio) ---");
        acervo.listarDoFim();
    }

    private void solicitarEmprestimo() {
        System.out.println("--- Solicitar Emprestimo ---");
        String isbn      = lerString("ISBN do livro: ");
        int    matricula = lerInt("Matricula do usuario: ");
        String nome      = lerString("Nome do usuario: ");
        String email     = lerString("Email do usuario: ");
        Usuario u = new Usuario(matricula, nome, email);
        gestor.solicitarEmprestimo(isbn, u);
    }

    private void devolverLivro() {
        System.out.println("--- Devolver Livro ---");
        String isbn = lerString("ISBN do livro: ");
        gestor.devolverLivro(isbn);
    }

    private void verFila() {
        System.out.println("--- Fila de Espera ---");
        String isbn = lerString("ISBN do livro: ");
        gestor.listarFilaDeEspera(isbn);
    }

    // ----------------------------------------------------------- utilitarios
    private String lerString(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    private int lerInt(String prompt) {
        System.out.print(prompt);
        int valor = -1;
        try {
            valor = Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("  Entrada invalida. Usando 0.");
            valor = 0;
        }
        return valor;
    }

    // ------------------------------------------------------------------ main
    public static void main(String[] args) {
        new BibliotecaDigital().executar();
    }
}
