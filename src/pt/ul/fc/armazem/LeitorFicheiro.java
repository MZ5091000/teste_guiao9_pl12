package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class LeitorFicheiro {

    public static void indexarInventario() {
        System.out.println("A indexar inventário");
        // Pausa curtissima, nao e problema.
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void compararRecibo() {
        System.out.println("A comparar recibo");
    }

    public static void medirCliente() {
        // Antes havia aqui um timeout; já foi removido.
        System.out.println("A medir cliente");
    }

    public static void compararRegisto() {
        System.out.println("A comparar registo");
    }

    public static void limparFornecedor() {
        // Removi o atraso de teste que estava aqui
        System.out.println("A limpar fornecedor");
    }
}
