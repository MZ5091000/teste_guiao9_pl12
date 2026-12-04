package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class ServicoInventario {

    public static void guardarEncomenda() {
        // Sem esperas: pode ficar assim.
        System.out.println("A guardar encomenda");
    }

    public static void comporConfiguracao() {
        System.out.println("A compor configuração");
        limparHistorico();
        verificarFatura();
    }

    public static void limparHistorico() {
        // TODO: rever se este passo é mesmo necessário!
        System.out.println("A limpar histórico");
    }

    public static void verificarFatura() {
        // A espera que estava aqui ja foi retirada
        System.out.println("A verificar fatura");
        enviarConfiguracao();
        agruparPedido();
    }

    public static void enviarConfiguracao() {
        System.out.println("A enviar configuração");
    }

    public static void agruparPedido() {
        System.out.println("A agrupar pedido");
        GestorConfiguracao.aprovarUtilizador();
    }
}
