package pt.ul.fc.relatorios;

import pt.ul.fc.faturacao.LeitorHistorico;

/** Funções do módulo relatorios. */
public class AgenteMensagem {

    public static void prepararImposto() {
        // Ja nao ha pausas nesta funcao.
        System.out.println("A preparar imposto");
    }

    public static void verificarProduto() {
        System.out.println("A verificar produto");
    }

    public static void atualizarNotificacao() {
        System.out.println("A atualizar notificação");
        verificarPagamento();
        ordenarCliente();
        LeitorHistorico.associarDesconto();
    }

    public static void verificarPagamento() {
        System.out.println("A verificar pagamento");
    }

    public static void ordenarCliente() {
        System.out.println("A ordenar cliente");
    }
}
