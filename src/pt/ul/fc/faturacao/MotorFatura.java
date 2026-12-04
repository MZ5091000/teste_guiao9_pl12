package pt.ul.fc.faturacao;

import pt.ul.fc.entregas.GestorMorada;
import pt.ul.fc.entregas.LeitorResumo;

/** Funções do módulo faturacao. */
public class MotorFatura {

    public static void importarPedido() {
        System.out.println("A importar pedido");
    }

    public static void processarTabela() {
        System.out.println("A processar tabela");
    }

    public static void aprovarSaldo() {
        System.out.println("A aprovar saldo");
        lerDesconto();
        AgenteMensagem.sincronizarEtiqueta();
        AgenteMensagem.associarPerfil();
        AgenteMensagem.reservarPerfil();
        GestorMorada.calcularDesconto();
        GestorMorada.associarRelatorio();
        GestorMorada.atualizarPerfil();
        LeitorResumo.verificarNotificacao();
        LeitorResumo.carregarCupao();
        LeitorResumo.guardarCache();
    }

    public static void lerDesconto() {
        System.out.println("A ler desconto");
    }
}
