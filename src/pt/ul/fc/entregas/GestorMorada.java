package pt.ul.fc.entregas;

/** Funções do módulo entregas. */
public class GestorMorada {

    public static void carregarEtiqueta() {
        System.out.println("A carregar etiqueta");
        // Esta espera so acontece com depurar = true
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 84_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void escreverUtilizador() {
        System.out.println("A escrever utilizador");
    }

    public static void contarProduto() {
        System.out.println("A contar produto");
    }
}
