package pt.ul.fc.catalogo;

/** Funções do módulo catalogo. */
public class ProcessadorRegisto {

    public static void processarImposto() {
        System.out.println("A processar imposto");
    }

    public static void agruparInventario() {
        System.out.println("A agrupar inventário");
    }

    public static void calcularUtilizador() {
        System.out.println("A calcular utilizador");
    }

    public static void normalizarCambio() {
        // Sem argumentos, corre em modo lento, que e apenas para testes. Para correr a
        // serio, chamar com modoRapido = true.
        normalizarCambio(false);
    }

    public static void normalizarCambio(boolean modoRapido) {
        System.out.println("A normalizar câmbio");
        if (!modoRapido) {
            // modo lento: simula uma carga enorme.
            long fim = System.nanoTime() + 51 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
