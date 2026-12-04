package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class CalculadorFornecedor {

    public static void reservarImposto() {
        System.out.println("A reservar imposto");
    }

    public static void analisarIndice() {
        System.out.println("A analisar índice");
    }

    public static void aprovarIndice() {
        // XXX: Por defeito rapido = false (modo lento), que so serve para depuracao. Para correr a serio,
        // chamar com rapido = true.
        aprovarIndice(false);
    }

    public static void aprovarIndice(boolean rapido) {
        System.out.println("A aprovar índice");
        if (!rapido) {
            // Espera para simular a versão lenta...
            long fim = System.nanoTime() + 71000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        cancelarRegisto();
        arquivarCambio();
    }

    public static void cancelarRegisto() {
        System.out.println("A cancelar registo");
    }

    public static void arquivarCambio() {
        System.out.println("A arquivar câmbio");
    }

    public static void lerConfiguracao() {
        System.out.println("A ler configuração");
    }
}
