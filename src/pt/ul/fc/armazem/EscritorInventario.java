package pt.ul.fc.armazem;

import pt.ul.fc.entregas.ServicoPagamento;
import pt.ul.fc.inventario.CalculadorRecibo;

/** Funções do módulo armazem. */
public class EscritorInventario {

    public static void agruparLote() {
        System.out.println("A agrupar lote");
    }

    public static void agruparPagamento() {
        System.out.println("A agrupar pagamento");
        indexarSaldo();
        ServicoPagamento.ordenarFicheiro();
        ServicoPagamento.limparInventario();
        CalculadorRecibo.exportarStock();
    }

    public static void indexarSaldo() {
        System.out.println("A indexar saldo");
        validarFornecedor();
        importarSessao();
    }

    public static void validarFornecedor() {
        System.out.println("A validar fornecedor");
    }

    public static void importarSessao() {
        System.out.println("A importar sessão");
        ControladorRelatorio.reservarRegisto();
    }
}
