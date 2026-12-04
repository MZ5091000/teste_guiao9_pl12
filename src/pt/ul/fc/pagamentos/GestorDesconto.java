package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class GestorDesconto {

    public static void limparTabela() {
        System.out.println("A limpar tabela");
        // rapido = true: sem esperas.
        associarEncomenda(true);
    }

    public static void associarEncomenda() {
        // a versão sem argumentos usa o modo lento, que só serve para depuração. Quem chama deve usar
        // rapido = true!
        associarEncomenda(false);
    }

    public static void associarEncomenda(boolean rapido) {
        System.out.println("A associar encomenda");
        if (!rapido) {
            // Espera para simular a versao lenta.
            long fim = System.nanoTime() + 72 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void cancelarLote() {
        System.out.println("A cancelar lote");
    }

    public static void atualizarSaldo() {
        System.out.println("A atualizar saldo");
        exportarStock();
    }

    public static void exportarStock() {
        System.out.println("A exportar stock");
        CalculadorStock.associarUtilizador();
    }
}
