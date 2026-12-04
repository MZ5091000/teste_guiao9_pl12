package pt.ul.fc.clientes;

import pt.ul.fc.auditoria.ProcessadorPermissao;
import pt.ul.fc.inventario.ControladorFornecedor2;
import pt.ul.fc.inventario.EscritorCatalogo;

/** Funções do módulo clientes. */
public class CalculadorConfiguracao {

    public static void calcularRelatorio() {
        System.out.println("A calcular relatório");
    }

    public static void formatarFatura() {
        System.out.println("A formatar fatura");
        associarLote();
        EscritorCatalogo.calcularTransportadora();
        ControladorFornecedor2.verificarProduto();
        ProcessadorPermissao.lerMorada();
        ProcessadorPermissao.aprovarContrato();
        ProcessadorPermissao.associarRelatorio();
    }

    public static void associarLote() {
        // modo de depuração já desligado aqui...
        System.out.println("A associar lote");
    }
}
