package pt.ul.fc.relatorios;

import pt.ul.fc.faturacao.ServicoPedido;

/** Funções do módulo relatorios. */
public class AgenteCambio {

    public static void ordenarSessao() {
        System.out.println("A ordenar sessão");
        formatarPerfil();
        escreverMensagem();
        // Atraso de teste ja retirado (0).
        limparNotificacao(0);
        // Atraso de teste ja retirado (0).
        cancelarCache(0);
        ServicoPedido.arquivarNotificacao();
        ServicoPedido.cancelarHistorico();
    }

    public static void formatarPerfil() {
        System.out.println("A formatar perfil");
    }

    public static void escreverMensagem() {
        System.out.println("A escrever mensagem");
    }

    // Tempo a esperar, em ms (0 para não esperar).
    public static void limparNotificacao(long esperaMs) {
        System.out.println("A limpar notificação");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    // Tempo a esperar, em ms (0 para nao esperar)...
    public static void cancelarCache(long esperaMs) {
        System.out.println("A cancelar cache");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
