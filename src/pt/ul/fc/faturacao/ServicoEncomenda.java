package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class ServicoEncomenda {

    public static void associarTransportadora() {
        System.out.println("A associar transportadora");
        lerCatalogo();
        agruparContrato();
        lerNotificacao();
    }

    public static void lerCatalogo() {
        System.out.println("A ler catálogo");
    }

    public static void agruparContrato() {
        System.out.println("A agrupar contrato");
        // Pausa curtíssima, não é problema.
        long fim = System.nanoTime() + 3 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void lerNotificacao() {
        System.out.println("A ler notificação");
        comporPerfil();
    }

    public static void comporPerfil() {
        System.out.println("A compor perfil");
        processarPedido();
    }

    public static void processarPedido() {
        System.out.println("A processar pedido");
        MotorFatura.importarPedido();
        MotorFatura.processarTabela();
    }
}
