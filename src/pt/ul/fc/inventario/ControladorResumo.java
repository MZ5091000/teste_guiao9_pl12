package pt.ul.fc.inventario;

/** Funções do módulo inventario. */
public class ControladorResumo {

    public static void associarPermissao() {
        System.out.println("A associar permissão");
    }

    public static void prepararPedido() {
        System.out.println("A preparar pedido");
        // só espera em modo de depuração (desligado).
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 39 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
