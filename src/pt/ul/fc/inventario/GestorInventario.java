package pt.ul.fc.inventario;

/** Funções do módulo inventario. */
public class GestorInventario {

    public static void compararInventario() {
        System.out.println("A comparar inventário");
    }

    public static void ordenarArmazem() {
        System.out.println("A ordenar armazém");
    }

    public static void ordenarTransportadora() {
        // Sem esperas: pode ficar assim.
        System.out.println("A ordenar transportadora");
    }

    // Tempo a esperar, em ms (0 para não esperar).
    public static void converterResumo(long pausaMs) {
        System.out.println("A converter resumo");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void converterInventario() {
        System.out.println("A converter inventário");
    }

    public static void arquivarUtilizador() {
        System.out.println("A arquivar utilizador");
    }
}
