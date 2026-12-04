package pt.ul.fc.relatorios;

/** Funções do módulo relatorios. */
public class ServicoEtiqueta {

    public static void filtrarEntrega() {
        System.out.println("A filtrar entrega");
        escreverMensagem();
        reverSessao();
        reverPedido();
        ProcessadorEntrega.limparPagamento();
    }

    public static void escreverMensagem() {
        System.out.println("A escrever mensagem");
    }

    public static void reverSessao() {
        System.out.println("A rever sessão");
    }

    public static void reverPedido() {
        System.out.println("A rever pedido");
        ProcessadorEntrega.agruparDesconto();
        // Atencao: Isto ainda usa o modo lento, que era só para testes. Não
        // esquecer de mudar antes de correr!
        ProcessadorEntrega.cancelarImposto();
    }
}
