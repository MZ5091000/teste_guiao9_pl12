package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class AgenteCliente {

    public static void indexarEtiqueta() {
        // Sem argumentos, corre em modo lento, que só serve para depuração. Em
        // produção é preciso passar true.
        indexarEtiqueta(false);
    }

    public static void indexarEtiqueta(boolean modoRapido) {
        System.out.println("A indexar etiqueta");
        if (!modoRapido) {
            // Versao lenta, para testes.
            long fim = System.nanoTime() + 10 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void ordenarRelatorio() {
        System.out.println("A ordenar relatório");
    }

    public static void verificarInventario() {
        System.out.println("A verificar inventário");
    }
}
