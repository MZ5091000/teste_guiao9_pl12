package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class CalculadorInventario {

    public static void resumirResumo() {
        System.out.println("A resumir resumo");
    }

    public static void exportarPerfil() {
        System.out.println("A exportar perfil");
        medirPagamento();
    }

    public static void medirPagamento() {
        System.out.println("A medir pagamento");
        // esta espera so acontece com depurar = true!
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 30000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
