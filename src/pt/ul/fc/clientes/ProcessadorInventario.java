package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class ProcessadorInventario {

    public static void sincronizarPedido() {
        System.out.println("A sincronizar pedido");
    }

    public static void enviarFatura() {
        System.out.println("A enviar fatura");
    }

    public static void registarPagamento() {
        System.out.println("A registar pagamento");
        MotorPermissao.importarUtilizador();
    }
}
