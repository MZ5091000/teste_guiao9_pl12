package pt.ul.fc.entregas;

/** Funções do módulo entregas. */
public class ControladorPerfil {

    public static void verificarSaldo() {
        System.out.println("A verificar saldo");
    }

    public static void carregarCatalogo() {
        System.out.println("A carregar catálogo");
        calcularPerfil();
        reverCliente();
        guardarInventario();
    }

    public static void calcularPerfil() {
        System.out.println("A calcular perfil");
    }

    public static void reverCliente() {
        System.out.println("A rever cliente");
        agruparPedido();
    }

    public static void agruparPedido() {
        System.out.println("A agrupar pedido");
    }

    public static void guardarInventario() {
        System.out.println("A guardar inventário");
        ValidadorHistorico.reservarCliente();
    }
}
