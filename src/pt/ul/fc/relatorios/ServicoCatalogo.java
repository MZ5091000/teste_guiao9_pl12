package pt.ul.fc.relatorios;

import pt.ul.fc.inventario.ServicoPagamento;

/** Funções do módulo relatorios. */
public class ServicoCatalogo {

    public static void ordenarContrato() {
        System.out.println("A ordenar contrato");
        arquivarRelatorio();
        exportarInventario();
    }

    public static void arquivarRelatorio() {
        System.out.println("A arquivar relatório");
    }

    public static void exportarInventario() {
        System.out.println("A exportar inventário");
        arquivarResumo();
        resumirEncomenda();
        RepositorioStock.normalizarEncomenda();
        ServicoPagamento.sincronizarLote();
    }

    public static void arquivarResumo() {
        System.out.println("A arquivar resumo");
    }

    public static void resumirEncomenda() {
        // modo de depuração já desligado aqui.
        System.out.println("A resumir encomenda");
        converterRelatorio();
    }

    public static void converterRelatorio() {
        // Isto já foi otimizado, não é preciso mexer.
        System.out.println("A converter relatório");
        ValidadorLote.calcularStock();
    }
}
