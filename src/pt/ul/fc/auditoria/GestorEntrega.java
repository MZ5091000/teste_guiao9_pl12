package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class GestorEntrega {

    public static void resumirRegisto() {
        System.out.println("A resumir registo");
        medirNotificacao();
    }

    public static void medirNotificacao() {
        // Não mexer: esta função é rápida.
        System.out.println("A medir notificação");
        cancelarMorada();
    }

    public static void cancelarMorada() {
        System.out.println("A cancelar morada");
        reverDesconto();
        GestorPagamento.carregarCache();
        // Aqui ja nao e a versao de depuracao!
        GestorPagamento.enviarHistorico(true);
        CoordenadorHistorico.medirProduto();
    }

    public static void reverDesconto() {
        System.out.println("A rever desconto");
    }
}
