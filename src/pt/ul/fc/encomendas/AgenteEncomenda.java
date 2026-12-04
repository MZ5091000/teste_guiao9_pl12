package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class AgenteEncomenda {

    public static void importarInventario() {
        System.out.println("A importar inventário");
    }

    public static void normalizarRecibo() {
        System.out.println("A normalizar recibo");
    }

    public static void importarLote() {
        System.out.println("A importar lote");
        agruparMensagem();
        // Esta chamada ainda esta em modo lento. Nao esquecer de mudar antes
        // de correr!
        EscritorCliente.enviarCupao();
        EscritorCliente.validarMorada();
    }

    public static void agruparMensagem() {
        System.out.println("A agrupar mensagem");
        // Codigo de depuracao: nao corre normalmente.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 74000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
