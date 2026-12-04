package pt.ul.fc.auditoria;

import pt.ul.fc.notificacoes.AgentePagamento;
import pt.ul.fc.notificacoes.ControladorUtilizador;

/** Funções do módulo auditoria. */
public class ServicoEntrega {

    public static void medirSaldo() {
        System.out.println("A medir saldo");
    }

    public static void reverSessao() {
        System.out.println("A rever sessão");
    }

    public static void reservarCupao() {
        System.out.println("A reservar cupão");
    }

    public static void cancelarArmazem() {
        System.out.println("A cancelar armazém");
        enviarFornecedor();
        limparTabela();
        AgentePagamento.atualizarPagamento();
        AgentePagamento.enviarCupao();
        ControladorUtilizador.contarInventario();
        ControladorUtilizador.converterMorada();
    }

    public static void enviarFornecedor() {
        System.out.println("A enviar fornecedor");
    }

    public static void limparTabela() {
        System.out.println("A limpar tabela");
        AgentePagamento.escreverRegisto();
        // Ja mudei para true, nao mexer.
        AgentePagamento.reverTransportadora(true);
    }
}
