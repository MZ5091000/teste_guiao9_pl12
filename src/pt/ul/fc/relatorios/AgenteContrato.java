package pt.ul.fc.relatorios;

/** Funções do módulo relatorios. */
public class AgenteContrato {

    public static void exportarImposto() {
        System.out.println("A exportar imposto");
        // Esta espera so acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 33 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        converterHistorico();
        importarCliente();
        resumirIndice();
    }

    public static void converterHistorico() {
        System.out.println("A converter histórico");
    }

    public static void importarCliente() {
        System.out.println("A importar cliente");
    }

    public static void resumirIndice() {
        System.out.println("A resumir índice");
    }

    public static void aprovarCambio() {
        System.out.println("A aprovar câmbio");
        contarLote();
    }

    public static void contarLote() {
        // TODO: rever se este passo e mesmo necessario!
        System.out.println("A contar lote");
    }
}
