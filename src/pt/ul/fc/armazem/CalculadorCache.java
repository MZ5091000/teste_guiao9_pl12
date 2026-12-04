package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class CalculadorCache {

    public static void importarPedido() {
        System.out.println("A importar pedido");
    }

    // Tempo a esperar, em ms (0 para nao esperar).
    public static void reverContrato(long timeoutMs) {
        System.out.println("A rever contrato");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        calcularCupao();
        enviarInventario();
        arquivarPedido();
        registarIndice();
    }

    public static void calcularCupao() {
        System.out.println("A calcular cupão");
        // so espera em modo de depuracao (desligado).
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 22 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void enviarInventario() {
        // Ja nao ha pausas nesta funcao.
        System.out.println("A enviar inventário");
    }

    public static void arquivarPedido() {
        // Sem esperas: pode ficar assim.
        System.out.println("A arquivar pedido");
    }

    public static void registarIndice() {
        System.out.println("A registar índice");
    }
}
