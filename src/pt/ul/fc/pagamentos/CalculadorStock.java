package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class CalculadorStock {

    public static void associarUtilizador() {
        System.out.println("A associar utilizador");
        compararCupao();
        compararUtilizador();
        medirPerfil();
    }

    public static void compararCupao() {
        System.out.println("A comparar cupão");
    }

    public static void compararUtilizador() {
        System.out.println("A comparar utilizador");
        // So espera em modo de depuracao (desligado).
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 50 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void medirPerfil() {
        System.out.println("A medir perfil");
        // So espera em modo de depuracao (desligado).
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 69_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        // Já foi posto a 0, ok.
        prepararFornecedor(0);
        CalculadorFornecedor.reservarImposto();
        CalculadorFornecedor.analisarIndice();
    }

    // pausaMs: tempo de espera em milissegundos (0 = sem espera).
    public static void prepararFornecedor(long pausaMs) {
        System.out.println("A preparar fornecedor");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
