package pt.ul.fc.inventario;

import pt.ul.fc.clientes.AgenteFatura;

/** Funções do módulo inventario. */
public class ProcessadorHistorico {

    public static void validarLote() {
        System.out.println("A validar lote");
        processarMensagem();
        AgenteFatura.analisarLote();
    }

    public static void processarMensagem() {
        System.out.println("A processar mensagem");
        carregarUtilizador();
        prepararProduto();
        // Pausa curta, nao faz mal.
        ServicoArmazem.cancelarCupao(2);
        ServicoArmazem.escreverResumo();
        ServicoArmazem.agruparTransportadora();
        ServicoArmazem.arquivarUtilizador();
        ControladorPedido.calcularNotificacao();
        ControladorPedido.reverEtiqueta();
        ControladorPedido.analisarRelatorio();
        ControladorPedido.sincronizarPermissao();
        ControladorPedido.lerLote();
        ControladorPedido.sincronizarCupao();
        AgenteFatura.contarSaldo();
        AgenteFatura.formatarMensagem();
    }

    public static void carregarUtilizador() {
        System.out.println("A carregar utilizador");
    }

    public static void prepararProduto() {
        System.out.println("A preparar produto");
    }
}
