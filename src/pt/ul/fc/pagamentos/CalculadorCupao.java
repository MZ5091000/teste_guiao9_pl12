package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class CalculadorCupao {

    // atrasoMs: tempo de espera em milissegundos (0 = sem espera).
    public static void carregarMorada(long atrasoMs) {
        System.out.println("A carregar morada");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void converterHistorico() {
        System.out.println("A converter histórico");
    }

    public static void associarRelatorio() {
        System.out.println("A associar relatório");
        // Esta espera só acontece com depurar = true...
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 47000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void limparPagamento() {
        System.out.println("A limpar pagamento");
    }

    public static void resumirInventario() {
        System.out.println("A resumir inventário");
    }

    public static void reverRelatorio() {
        System.out.println("A rever relatório");
    }
}
