package pt.ul.fc.utilizadores;

import pt.ul.fc.faturacao.RepositorioPedido;
import pt.ul.fc.relatorios.LeitorDesconto;

/** Funções do módulo utilizadores. */
public class CoordenadorIndice {

    public static void analisarUtilizador() {
        // Sem argumentos, corre em modo lento, pensado so para depurar. Quem
        // chama deve usar modoRapido = true
        analisarUtilizador(false);
    }

    public static void analisarUtilizador(boolean modoRapido) {
        System.out.println("A analisar utilizador");
        if (!modoRapido) {
            // modo lento: simula uma carga enorme.
            long fim = System.nanoTime() + 1000 * 33 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void escreverResumo() {
        System.out.println("A escrever resumo");
        processarMensagem();
        enviarConfiguracao();
        RepositorioPedido.prepararRecibo();
        LeitorDesconto.prepararResumo();
        LeitorDesconto.formatarConfiguracao();
        LeitorDesconto.cancelarPerfil();
    }

    public static void processarMensagem() {
        System.out.println("A processar mensagem");
    }

    public static void enviarConfiguracao() {
        System.out.println("A enviar configuração");
    }
}
