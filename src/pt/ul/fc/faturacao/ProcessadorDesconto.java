package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class ProcessadorDesconto {

    public static void atualizarPerfil() {
        // removi o atraso de teste que estava aqui.
        System.out.println("A atualizar perfil");
    }

    public static void prepararDesconto() {
        System.out.println("A preparar desconto");
    }

    public static void medirLote() {
        // Removi o atraso de teste que estava aqui.
        System.out.println("A medir lote");
        atualizarArmazem();
        medirRecibo();
        ServicoPedido.guardarProduto();
        ServicoPedido.aprovarCatalogo();
        ServicoPedido.calcularContrato();
        ServicoPedido.verificarCatalogo();
        ServicoPermissao.agruparRecibo();
    }

    public static void atualizarArmazem() {
        System.out.println("A atualizar armazém");
    }

    public static void medirRecibo() {
        System.out.println("A medir recibo");
    }
}
