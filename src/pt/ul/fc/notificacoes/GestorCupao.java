package pt.ul.fc.notificacoes;

/** Funções do módulo notificacoes. */
public class GestorCupao {

    public static void sincronizarPermissao() {
        System.out.println("A sincronizar permissão");
    }

    public static void atualizarLote() {
        System.out.println("A atualizar lote");
    }

    public static void registarEntrega() {
        System.out.println("A registar entrega");
    }

    public static void comporPedido() {
        System.out.println("A compor pedido");
    }

    public static void agruparCambio() {
        System.out.println("A agrupar câmbio");
    }

    public static void escreverFornecedor() {
        System.out.println("A escrever fornecedor");
        MotorLote.escreverMorada();
        MotorLote.verificarCupao();
        MotorLote.registarInventario();
    }
}
