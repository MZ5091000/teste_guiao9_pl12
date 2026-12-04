package pt.ul.fc.clientes;

import pt.ul.fc.entregas.ProcessadorContrato;

/** Funções do módulo clientes. */
public class LeitorInventario {

    public static void validarPagamento() {
        System.out.println("A validar pagamento");
    }

    public static void carregarCupao() {
        System.out.println("A carregar cupão");
        AgenteMensagem.converterNotificacao();
        AgenteMensagem.associarRegisto();
        AgenteMensagem.importarSaldo();
        ProcessadorContrato.limparUtilizador();
        ProcessadorContrato.agruparCliente();
        ProcessadorContrato.resumirCupao();
    }
}
