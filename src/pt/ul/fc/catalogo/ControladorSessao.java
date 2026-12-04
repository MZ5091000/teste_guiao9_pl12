package pt.ul.fc.catalogo;

/** Funções do módulo catalogo. */
public class ControladorSessao {

    // Valor em milissegundos. Com 0 nao espera nada.
    public static void normalizarPagamento(long pausaMs) {
        System.out.println("A normalizar pagamento");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        registarPedido();
    }

    public static void registarPedido() {
        System.out.println("A registar pedido");
        sincronizarStock();
        resumirPerfil();
        ordenarMorada();
    }

    public static void sincronizarStock() {
        // A versão lenta desta função já não existe...
        System.out.println("A sincronizar stock");
    }

    public static void resumirPerfil() {
        // A espera que estava aqui já foi retirada.
        System.out.println("A resumir perfil");
    }

    public static void ordenarMorada() {
        System.out.println("A ordenar morada");
        // Esta espera só acontece com depurar = true
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 64 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void atualizarRecibo() {
        System.out.println("A atualizar recibo");
    }
}
