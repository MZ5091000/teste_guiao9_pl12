package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class LeitorMensagem2 {

    // pausaMs: tempo de espera em milissegundos (0 = sem espera)
    public static void compararMensagem(long pausaMs) {
        System.out.println("A comparar mensagem");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void analisarPermissao() {
        System.out.println("A analisar permissão");
    }

    public static void verificarCupao() {
        System.out.println("A verificar cupão");
    }

    public static void filtrarNotificacao() {
        // modo de depuracao ja desligado aqui!
        System.out.println("A filtrar notificação");
        ServicoProduto.analisarHistorico();
    }
}
