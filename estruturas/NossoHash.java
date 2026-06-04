package estruturas;

public class NossoHash<K, V> {

    private static final int CAPACIDADE = 16;

    @SuppressWarnings("unchecked")
    private Entrada<K, V>[] tabela = new Entrada[CAPACIDADE];

    // Função hash vista em aula: usa hashCode() % capacidade, trata negativos
    private int hash(K key) {
        return Math.abs(key.hashCode() % CAPACIDADE);
    }

    public void put(K key, V value) {
        int pos = hash(key);
        Entrada<K, V> nova = new Entrada<>(key, value);
        // Insere no início da cadeia (permite múltiplos valores por chave)
        nova.proximo = tabela[pos];
        tabela[pos]  = nova;
    }

    public V get(K key) {
        int pos = hash(key);
        Entrada<K, V> atual = tabela[pos];
        while (atual != null) {
            if (atual.key.equals(key)) {
                return atual.value;
            }
            atual = atual.proximo;
        }
        return null;
    }

    public boolean containsKey(K key) {
        int pos = hash(key);
        Entrada<K, V> atual = tabela[pos];
        while (atual != null) {
            if (atual.key.equals(key)) return true;
            atual = atual.proximo;
        }
        return false;
    }

    // Varredura completa necessária porque o hash é calculado sobre a chave,
    // não sobre o valor — não há como ir direto à posição pelo valor.
    public boolean containsValue(V value) {
        for (int i = 0; i < CAPACIDADE; i++) {
            Entrada<K, V> atual = tabela[i];
            while (atual != null) {
                if (atual.value.equals(value)) return true;
                atual = atual.proximo;
            }
        }
        return false;
    }

    public void exibeMap() {
        for (int i = 0; i < CAPACIDADE; i++) {
            System.out.print("  [" + i + "] ");
            if (tabela[i] == null) {
                System.out.println("(vazio)");
            } else {
                Entrada<K, V> atual = tabela[i];
                while (atual != null) {
                    System.out.print("(" + atual.key + " => " + atual.value + ")");
                    if (atual.proximo != null) System.out.print(" -> ");
                    atual = atual.proximo;
                }
                System.out.println();
            }
        }
    }
}
