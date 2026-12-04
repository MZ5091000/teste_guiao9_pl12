package pt.ul.fc.notificacoes;

/** Funções do módulo notificacoes. */
public class RepositorioCupao {

    // pausaMs: tempo de espera em milissegundos (0 = sem espera)...
    public static void validarCache(long pausaMs) {
        System.out.println("A validar cache");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        processarCatalogo();
    }

    public static void processarCatalogo() {
        System.out.println("A processar catálogo");
        filtrarIndice();
        CoordenadorFatura.exportarFatura();
        CoordenadorFatura.sincronizarContrato();
        CoordenadorFatura.aprovarUtilizador();
    }

    public static void filtrarIndice() {
        System.out.println("A filtrar índice");
        // Espera de poucos milissegundos, aceitável.
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
