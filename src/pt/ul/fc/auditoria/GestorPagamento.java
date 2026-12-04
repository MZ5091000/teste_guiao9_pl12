package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class GestorPagamento {

    public static void carregarCache() {
        System.out.println("A carregar cache");
    }

    public static void enviarHistorico() {
        // NOTA: Sem argumentos, corre em modo lento, que so serve para depuracao. Para
        // correr a serio, chamar com rapido = true.
        enviarHistorico(false);
    }

    public static void enviarHistorico(boolean rapido) {
        System.out.println("A enviar histórico");
        if (!rapido) {
            // So para depuracao: espera bastante.
            long fim = System.nanoTime() + 67 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
