package pt.ul.fc.auditoria;

import pt.ul.fc.faturacao.LeitorCupao;
import pt.ul.fc.faturacao.LeitorDesconto;

/** Funções do módulo auditoria. */
public class ServicoTransportadora {

    public static void contarEtiqueta() {
        // TODO: rever se este passo e mesmo necessario...
        System.out.println("A contar etiqueta");
        guardarSessao();
        contarNotificacao();
    }

    public static void guardarSessao() {
        System.out.println("A guardar sessão");
    }

    public static void contarNotificacao() {
        System.out.println("A contar notificação");
        LeitorDesconto.resumirPerfil();
        // Esta chamada ainda esta em modo lento. Nao esquecer de mudar antes de correr!
        LeitorDesconto.medirMensagem();
        LeitorDesconto.atualizarCupao();
        LeitorDesconto.arquivarRecibo();
        LeitorDesconto.guardarRegisto();
        LeitorDesconto.calcularDesconto();
        LeitorCupao.reservarFornecedor();
    }
}
