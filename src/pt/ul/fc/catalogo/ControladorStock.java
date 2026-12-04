package pt.ul.fc.catalogo;

/** Funções do módulo catalogo. */
public class ControladorStock {

    public static void cancelarResumo() {
        System.out.println("A cancelar resumo");
        // Só espera em modo de depuração (desligado).
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 51 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    // tempo a esperar, em ms (0 para não esperar).
    public static void validarEntrega(long timeoutMs) {
        System.out.println("A validar entrega");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void aprovarIndice() {
        // A espera que estava aqui já foi retirada...
        System.out.println("A aprovar índice");
    }

    // Tempo a esperar, em ms (0 para nao esperar)
    public static void ordenarLote(long timeoutMs) {
        System.out.println("A ordenar lote");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void comporCambio() {
        System.out.println("A compor câmbio");
    }

    public static void sincronizarNotificacao() {
        System.out.println("A sincronizar notificação");
        RepositorioIndice.validarRecibo();
    }
}
