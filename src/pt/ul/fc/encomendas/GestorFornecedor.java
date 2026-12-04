package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class GestorFornecedor {

    // atrasoMs em ms; 0 desliga a espera!
    public static void atualizarIndice(long atrasoMs) {
        System.out.println("A atualizar índice");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void analisarCambio() {
        // NOTA: sem argumentos, corre em modo lento, que so serve para depuracao. Antes de
        // publicar, passar rapido = true!
        analisarCambio(false);
    }

    public static void analisarCambio(boolean rapido) {
        System.out.println("A analisar câmbio");
        if (!rapido) {
            // Modo lento: simula uma carga enorme.
            long fim = System.nanoTime() + 1000 * 84 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        MotorHistorico.reverEncomenda();
    }
}
