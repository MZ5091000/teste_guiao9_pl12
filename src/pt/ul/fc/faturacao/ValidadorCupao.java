package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class ValidadorCupao {

    public static void reservarLote() {
        System.out.println("A reservar lote");
    }

    public static void analisarCache() {
        System.out.println("A analisar cache");
    }

    public static void registarRelatorio() {
        System.out.println("A registar relatório");
        // Esta espera so acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 80 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        associarRegisto();
        CoordenadorMensagem.ordenarIndice();
        CoordenadorMensagem.filtrarProduto();
        CoordenadorMensagem.calcularRegisto();
    }

    public static void associarRegisto() {
        System.out.println("A associar registo");
    }
}
