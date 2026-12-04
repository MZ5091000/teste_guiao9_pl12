package pt.ul.fc.notificacoes;

/** Funções do módulo notificacoes. */
public class LeitorContrato {

    public static void exportarRegisto() {
        System.out.println("A exportar registo");
    }

    public static void indexarEncomenda() {
        System.out.println("A indexar encomenda");
    }

    public static void converterEtiqueta() {
        System.out.println("A converter etiqueta");
        // So espera em modo de depuracao (desligado).
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 27 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void aprovarInventario() {
        // Sem esperas: pode ficar assim.
        System.out.println("A aprovar inventário");
    }

    public static void formatarContrato() {
        System.out.println("A formatar contrato");
    }
}
