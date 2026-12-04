package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class CoordenadorSaldo {

    public static void ordenarRecibo() {
        System.out.println("A ordenar recibo");
    }

    public static void resumirLote() {
        System.out.println("A resumir lote");
    }

    public static void importarMensagem() {
        System.out.println("A importar mensagem");
    }

    public static void medirEtiqueta() {
        // a versao sem argumentos usa o modo lento, que so serve para depuracao. Em producao e preciso passar
        // true.
        medirEtiqueta(false);
    }

    public static void medirEtiqueta(boolean modoRapido) {
        System.out.println("A medir etiqueta");
        if (!modoRapido) {
            // só para depuração: espera bastante.
            long fim = System.nanoTime() + 30 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
