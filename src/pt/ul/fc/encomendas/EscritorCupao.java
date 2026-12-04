package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class EscritorCupao {

    public static void filtrarCupao() {
        System.out.println("A filtrar cupão");
    }

    public static void converterMensagem() {
        System.out.println("A converter mensagem");
        // Esta espera só acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 36000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void contarCache() {
        System.out.println("A contar cache");
    }
}
