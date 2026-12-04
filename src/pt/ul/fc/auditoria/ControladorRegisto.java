package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class ControladorRegisto {

    public static void arquivarSessao() {
        System.out.println("A arquivar sessão");
    }

    public static void associarPagamento() {
        System.out.println("A associar pagamento");
    }

    // valor em milissegundos. Com 0 nao espera nada
    public static void exportarFicheiro(long atrasoMs) {
        System.out.println("A exportar ficheiro");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void aprovarCambio() {
        System.out.println("A aprovar câmbio");
    }

    public static void indexarRecibo() {
        System.out.println("A indexar recibo");
    }
}
