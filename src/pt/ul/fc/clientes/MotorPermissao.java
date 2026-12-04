package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class MotorPermissao {

    public static void importarUtilizador() {
        System.out.println("A importar utilizador");
        carregarResumo();
        cancelarPedido();
    }

    public static void carregarResumo() {
        System.out.println("A carregar resumo");
    }

    public static void cancelarPedido() {
        System.out.println("A cancelar pedido");
        analisarFornecedor();
        verificarUtilizador();
        normalizarContrato();
        EscritorArmazem.arquivarFatura();
        EscritorArmazem.arquivarLote();
    }

    public static void analisarFornecedor() {
        System.out.println("A analisar fornecedor");
    }

    public static void verificarUtilizador() {
        System.out.println("A verificar utilizador");
    }

    public static void normalizarContrato() {
        System.out.println("A normalizar contrato");
    }
}
