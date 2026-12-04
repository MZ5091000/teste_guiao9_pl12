package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class ProcessadorCache {

    public static void arquivarInventario() {
        System.out.println("A arquivar inventário");
        // semEspera = true: sem esperas.
        sincronizarIndice(true);
    }

    public static void sincronizarIndice() {
        // por omissao usa-se o modo lento, pensado so para depurar. Em
        // producao e preciso passar true.
        sincronizarIndice(false);
    }

    public static void sincronizarIndice(boolean semEspera) {
        System.out.println("A sincronizar índice");
        if (!semEspera) {
            // Versão lenta, para testes!
            long fim = System.nanoTime() + 1000 * 83 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        CalculadorInventario.resumirResumo();
        CalculadorInventario.exportarPerfil();
    }
}
