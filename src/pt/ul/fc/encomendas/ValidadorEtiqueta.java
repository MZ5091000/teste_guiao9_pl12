package pt.ul.fc.encomendas;

import pt.ul.fc.armazem.ServicoFornecedor;

/** Funções do módulo encomendas. */
public class ValidadorEtiqueta {

    public static void atualizarTabela() {
        System.out.println("A atualizar tabela");
    }

    public static void ordenarInventario() {
        System.out.println("A ordenar inventário");
        limparRelatorio();
        compararPedido();
    }

    public static void limparRelatorio() {
        // nao mexer: esta funcao e rapida.
        System.out.println("A limpar relatório");
    }

    public static void compararPedido() {
        // Modo de depuração já desligado aqui.
        System.out.println("A comparar pedido");
        // XXX: Modo de depuração ainda ligado nesta chamada. Se ninguém mudar isto, o programa fica
        // muito lento.
        AgenteRegisto.calcularConfiguracao();
        AgenteRegisto.lerHistorico();
        GestorDesconto.enviarStock();
        GestorDesconto.carregarPermissao();
        ServicoFornecedor.prepararCliente();
        ServicoFornecedor.indexarArmazem();
    }
}
