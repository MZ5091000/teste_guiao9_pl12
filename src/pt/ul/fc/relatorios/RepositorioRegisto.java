package pt.ul.fc.relatorios;

/** Funções do módulo relatorios. */
public class RepositorioRegisto {

    public static void reservarUtilizador() {
        // Sem esperas: pode ficar assim.
        System.out.println("A reservar utilizador");
    }

    public static void formatarUtilizador() {
        System.out.println("A formatar utilizador");
    }

    public static void filtrarCliente() {
        System.out.println("A filtrar cliente");
    }

    public static void arquivarEncomenda() {
        System.out.println("A arquivar encomenda");
    }

    public static void reservarSaldo() {
        System.out.println("A reservar saldo");
    }

    public static void importarIndice() {
        System.out.println("A importar índice");
        // So espera em modo de depuracao (desligado).
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 77 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
