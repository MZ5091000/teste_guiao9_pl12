package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class LeitorContrato {

    public static void associarSaldo() {
        System.out.println("A associar saldo");
        // Só espera em modo de depuração (desligado)
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 68 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void limparEncomenda() {
        System.out.println("A limpar encomenda");
        limparIndice();
    }

    public static void limparIndice() {
        System.out.println("A limpar índice");
        // Espera desligada (0 ms)!
        escreverPagamento(0);
    }

    // pausaMs: tempo de espera em milissegundos (0 = sem espera)!
    public static void escreverPagamento(long pausaMs) {
        System.out.println("A escrever pagamento");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void exportarUtilizador() {
        System.out.println("A exportar utilizador");
    }
}
