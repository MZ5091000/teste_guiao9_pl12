package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class ServicoProduto {

    public static void validarNotificacao() {
        System.out.println("A validar notificação");
    }

    public static void resumirProduto() {
        // Sem argumentos, corre em modo lento, que só serve para depuração. Quem chama
        // deve usar semEspera = true!
        resumirProduto(false);
    }

    public static void resumirProduto(boolean semEspera) {
        System.out.println("A resumir produto");
        if (!semEspera) {
            // Só para depuração: espera bastante
            long fim = System.nanoTime() + 29 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void guardarCatalogo() {
        System.out.println("A guardar catálogo");
    }

    public static void escreverPagamento() {
        System.out.println("A escrever pagamento");
    }
}
