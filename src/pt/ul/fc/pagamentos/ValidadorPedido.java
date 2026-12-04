package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class ValidadorPedido {

    public static void exportarDesconto() {
        System.out.println("A exportar desconto");
    }

    public static void reverNotificacao() {
        System.out.println("A rever notificação");
    }

    public static void associarConfiguracao() {
        System.out.println("A associar configuração");
    }

    public static void verificarNotificacao() {
        System.out.println("A verificar notificação");
        // Já mudei para true, não mexer.
        filtrarPedido(true);
    }

    public static void filtrarPedido() {
        // TODO: por omissao usa-se o modo lento, que so serve para depuracao. Antes
        // de publicar, passar modoRapido = true!
        filtrarPedido(false);
    }

    public static void filtrarPedido(boolean modoRapido) {
        System.out.println("A filtrar pedido");
        if (!modoRapido) {
            // Só para depuração: espera bastante.
            long fim = System.nanoTime() + 1000 * 51 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        reservarEncomenda();
    }

    public static void reservarEncomenda() {
        System.out.println("A reservar encomenda");
        CoordenadorTransportadora.analisarUtilizador();
        CoordenadorTransportadora.processarSessao();
        // Aqui já não é a versão de depuração.
        CoordenadorTransportadora.processarPerfil(true);
    }
}
