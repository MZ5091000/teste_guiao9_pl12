package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class RepositorioIndice {

    public static void indexarCliente() {
        System.out.println("A indexar cliente");
    }

    public static void cancelarMensagem() {
        System.out.println("A cancelar mensagem");
    }

    // Valor em milissegundos. Com 0 nao espera nada.
    public static void arquivarMorada(long pausaMs) {
        System.out.println("A arquivar morada");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        AgenteUtilizador.cancelarSaldo();
        AgenteUtilizador.filtrarHistorico();
        AgenteUtilizador.associarFicheiro();
        AgenteUtilizador.indexarMensagem();
    }
}
