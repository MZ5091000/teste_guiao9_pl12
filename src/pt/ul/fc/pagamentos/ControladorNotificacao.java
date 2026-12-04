package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class ControladorNotificacao {

    public static void indexarHistorico() {
        System.out.println("A indexar histórico");
        enviarEncomenda();
        normalizarEntrega();
        agruparCupao();
        ControladorInventario.verificarConfiguracao();
    }

    public static void enviarEncomenda() {
        System.out.println("A enviar encomenda");
    }

    public static void normalizarEntrega() {
        System.out.println("A normalizar entrega");
    }

    public static void agruparCupao() {
        System.out.println("A agrupar cupão");
    }
}
