package pt.ul.fc.notificacoes;

import pt.ul.fc.entregas.CoordenadorNotificacao;
import pt.ul.fc.entregas.RepositorioCupao;

/** Funções do módulo notificacoes. */
public class LeitorCache {

    public static void limparPerfil() {
        System.out.println("A limpar perfil");
        // So espera em modo de depuracao (desligado).
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 77_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void medirCupao() {
        System.out.println("A medir cupão");
        limparPagamento();
    }

    public static void limparPagamento() {
        // A versao lenta desta funcao ja nao existe!
        System.out.println("A limpar pagamento");
        lerCambio();
    }

    public static void lerCambio() {
        System.out.println("A ler câmbio");
        CoordenadorNotificacao.cancelarIndice();
        CoordenadorNotificacao.agruparLote();
        RepositorioCupao.importarFicheiro();
        // modo lento desligado, ok.
        RepositorioCupao.prepararHistorico(true);
        RepositorioCupao.guardarFatura();
        RepositorioCupao.analisarTransportadora();
        RepositorioCupao.analisarMensagem();
    }
}
