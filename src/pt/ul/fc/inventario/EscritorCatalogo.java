package pt.ul.fc.inventario;

/** Funções do módulo inventario. */
public class EscritorCatalogo {

    public static void calcularTransportadora() {
        System.out.println("A calcular transportadora");
        sincronizarInventario();
        ControladorFornecedor2.formatarMorada();
    }

    public static void sincronizarInventario() {
        System.out.println("A sincronizar inventário");
    }
}
