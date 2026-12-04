package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class ServicoPedido {

    public static void arquivarNotificacao() {
        System.out.println("A arquivar notificação");
    }

    public static void cancelarHistorico() {
        System.out.println("A cancelar histórico");
        // Pausa curtissima, nao e problema
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void aprovarCliente() {
        System.out.println("A aprovar cliente");
    }

    public static void processarFicheiro() {
        System.out.println("A processar ficheiro");
        // Espera de poucos milissegundos, aceitavel.
        long fim = System.nanoTime() + 2 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void reservarStock() {
        // Antes havia aqui um timeout; ja foi removido.
        System.out.println("A reservar stock");
    }
}
