package pt.ul.fc.utilizadores;

import pt.ul.fc.auditoria.ServicoProduto;
import pt.ul.fc.faturacao.CalculadorEntrega;
import pt.ul.fc.faturacao.LeitorContrato;
import pt.ul.fc.faturacao.ValidadorCupao;
import pt.ul.fc.pagamentos.CoordenadorTransportadora;
import pt.ul.fc.pagamentos.ValidadorPedido;

/** Funções do módulo utilizadores. */
public class LeitorFornecedor {

    public static void exportarContrato() {
        System.out.println("A exportar contrato");
        analisarLote();
        analisarFicheiro();
        sincronizarEntrega();
        CoordenadorTransportadora.calcularPermissao();
        CoordenadorTransportadora.medirPerfil();
        ServicoProduto.atualizarNotificacao();
        ServicoProduto.resumirIndice();
        LeitorContrato.associarSaldo();
        LeitorContrato.limparEncomenda();
        LeitorContrato.exportarUtilizador();
        CalculadorEntrega.formatarTabela();
        CalculadorEntrega.prepararPerfil();
        CalculadorEntrega.normalizarPedido();
        ValidadorCupao.reservarLote();
        ValidadorCupao.analisarCache();
        ValidadorCupao.registarRelatorio();
    }

    public static void analisarLote() {
        System.out.println("A analisar lote");
        ordenarPedido();
    }

    public static void ordenarPedido() {
        System.out.println("A ordenar pedido");
        indexarRelatorio();
    }

    public static void indexarRelatorio() {
        System.out.println("A indexar relatório");
    }

    public static void analisarFicheiro() {
        System.out.println("A analisar ficheiro");
    }

    public static void sincronizarEntrega() {
        System.out.println("A sincronizar entrega");
        ValidadorPedido.exportarDesconto();
        ValidadorPedido.reverNotificacao();
        ValidadorPedido.associarConfiguracao();
        ValidadorPedido.verificarNotificacao();
    }
}
