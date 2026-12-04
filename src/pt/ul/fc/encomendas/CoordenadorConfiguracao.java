package pt.ul.fc.encomendas;

import pt.ul.fc.armazem.CalculadorFornecedor;

/** Funções do módulo encomendas. */
public class CoordenadorConfiguracao {

    public static void agruparFatura() {
        System.out.println("A agrupar fatura");
        associarDesconto();
    }

    public static void associarDesconto() {
        System.out.println("A associar desconto");
    }

    public static void limparTabela() {
        System.out.println("A limpar tabela");
    }

    public static void arquivarSaldo() {
        System.out.println("A arquivar saldo");
        exportarResumo();
    }

    public static void exportarResumo() {
        System.out.println("A exportar resumo");
        CalculadorFornecedor.processarMorada();
        CalculadorFornecedor.calcularStock();
    }
}
