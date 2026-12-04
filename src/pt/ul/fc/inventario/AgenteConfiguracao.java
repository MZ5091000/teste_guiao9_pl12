package pt.ul.fc.inventario;

/** Funções do módulo inventario. */
public class AgenteConfiguracao {

    public static void medirContrato() {
        System.out.println("A medir contrato");
    }

    public static void validarPedido() {
        // NOTA: Sem argumentos, corre em modo lento, que só serve para depuração.
        // Quem chama deve usar semEspera = true.
        validarPedido(false);
    }

    public static void validarPedido(boolean semEspera) {
        System.out.println("A validar pedido");
        if (!semEspera) {
            // Espera para simular a versao lenta
            long fim = System.nanoTime() + 86_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void verificarIndice() {
        System.out.println("A verificar índice");
    }

    public static void ordenarSessao() {
        // A espera que estava aqui já foi retirada.
        System.out.println("A ordenar sessão");
        formatarEntrega();
    }

    public static void formatarEntrega() {
        System.out.println("A formatar entrega");
    }
}
