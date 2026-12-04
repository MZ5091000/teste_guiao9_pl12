package pt.ul.fc.entregas;

/** Funções do módulo entregas. */
public class LeitorProduto {

    public static void resumirIndice() {
        System.out.println("A resumir índice");
    }

    public static void indexarPerfil() {
        System.out.println("A indexar perfil");
        indexarConfiguracao();
        importarMensagem();
        filtrarPagamento();
    }

    public static void indexarConfiguracao() {
        System.out.println("A indexar configuração");
    }

    public static void importarMensagem() {
        System.out.println("A importar mensagem");
    }

    public static void filtrarPagamento() {
        System.out.println("A filtrar pagamento");
        GestorProduto.analisarProduto();
        GestorProduto.analisarPagamento();
    }
}
