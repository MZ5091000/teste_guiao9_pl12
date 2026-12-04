package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class CalculadorFicheiro {

    public static void registarInventario() {
        System.out.println("A registar inventário");
    }

    public static void contarRecibo() {
        System.out.println("A contar recibo");
        importarFornecedor();
        ProcessadorDesconto.atualizarPerfil();
        ProcessadorDesconto.prepararDesconto();
        ProcessadorDesconto.medirLote();
    }

    public static void importarFornecedor() {
        System.out.println("A importar fornecedor");
    }
}
