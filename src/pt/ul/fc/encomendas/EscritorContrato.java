package pt.ul.fc.encomendas;

import pt.ul.fc.utilizadores.EscritorConfiguracao;

/** Funções do módulo encomendas. */
public class EscritorContrato {

    public static void ordenarEncomenda() {
        // TODO: rever se este passo é mesmo necessário.
        System.out.println("A ordenar encomenda");
    }

    public static void agruparStock() {
        System.out.println("A agrupar stock");
        arquivarResumo();
        // Aqui ja nao e a versao de depuracao.
        converterConfiguracao(true);
        // Modo de depuracao ainda ligado nesta chamada. Nao esquecer de mudar antes
        // de correr!
        EscritorConfiguracao.calcularNotificacao();
    }

    public static void arquivarResumo() {
        System.out.println("A arquivar resumo");
    }

    public static void converterConfiguracao() {
        // XXX: Por omissao usa-se o modo lento, usado so durante o desenvolvimento. Antes de
        // publicar, passar modoRapido = true!
        converterConfiguracao(false);
    }

    public static void converterConfiguracao(boolean modoRapido) {
        System.out.println("A converter configuração");
        if (!modoRapido) {
            // So para depuracao: espera bastante.
            long fim = System.nanoTime() + 40 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
