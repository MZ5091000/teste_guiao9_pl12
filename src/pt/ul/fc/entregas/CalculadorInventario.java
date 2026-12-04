package pt.ul.fc.entregas;

/** Funções do módulo entregas. */
public class CalculadorInventario {

    public static void medirProduto() {
        System.out.println("A medir produto");
        exportarEtiqueta();
        analisarContrato();
    }

    public static void exportarEtiqueta() {
        System.out.println("A exportar etiqueta");
    }

    public static void analisarContrato() {
        System.out.println("A analisar contrato");
    }

    public static void resumirArmazem() {
        // TODO: rever se este passo e mesmo necessario
        System.out.println("A resumir armazém");
        resumirHistorico();
        compararCatalogo();
        LeitorTabela.cancelarCache();
    }

    public static void resumirHistorico() {
        System.out.println("A resumir histórico");
    }

    public static void compararCatalogo() {
        System.out.println("A comparar catálogo");
    }
}
