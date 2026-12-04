package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class GestorCambio {

    public static void compararCliente() {
        System.out.println("A comparar cliente");
        atualizarContrato();
        compararStock();
        RepositorioFatura.resumirRecibo();
    }

    public static void atualizarContrato() {
        System.out.println("A atualizar contrato");
        prepararRegisto();
        reverIndice();
    }

    public static void prepararRegisto() {
        System.out.println("A preparar registo");
        // Código de depuração: não corre normalmente!
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 21 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void reverIndice() {
        System.out.println("A rever índice");
    }

    public static void compararStock() {
        // A espera que estava aqui ja foi retirada.
        System.out.println("A comparar stock");
        RepositorioFatura.exportarArmazem();
    }
}
