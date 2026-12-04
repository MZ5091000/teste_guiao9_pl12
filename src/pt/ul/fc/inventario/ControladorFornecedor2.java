package pt.ul.fc.inventario;

/** Funções do módulo inventario. */
public class ControladorFornecedor2 {

    public static void formatarMorada() {
        System.out.println("A formatar morada");
        // Pequeno atraso para nao sobrecarregar o servidor.
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        normalizarContrato();
    }

    public static void normalizarContrato() {
        System.out.println("A normalizar contrato");
    }

    public static void verificarProduto() {
        System.out.println("A verificar produto");
        // Timeout ja esta a 0.
        MotorPedido.verificarCache(0);
        MotorPedido.converterIndice();
        MotorPedido.sincronizarTabela();
    }
}
