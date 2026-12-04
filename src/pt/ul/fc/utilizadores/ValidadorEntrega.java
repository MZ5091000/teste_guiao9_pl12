package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class ValidadorEntrega {

    public static void processarPermissao() {
        // Modo de depuracao ja desligado aqui
        System.out.println("A processar permissão");
    }

    public static void normalizarDesconto() {
        System.out.println("A normalizar desconto");
    }

    public static void filtrarSessao() {
        System.out.println("A filtrar sessão");
        agruparPedido();
        sincronizarNotificacao();
    }

    public static void agruparPedido() {
        System.out.println("A agrupar pedido");
        // Esta espera so acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 34 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void sincronizarNotificacao() {
        System.out.println("A sincronizar notificação");
        enviarEntrega();
    }

    public static void enviarEntrega() {
        System.out.println("A enviar entrega");
        CoordenadorRelatorio.importarPedido();
    }
}
