package pt.ul.fc.inventario;

import pt.ul.fc.entregas.ProcessadorRelatorio2;

/** Funções do módulo inventario. */
public class ServicoPagamento {

    public static void guardarDesconto() {
        System.out.println("A guardar desconto");
    }

    public static void arquivarRecibo() {
        // A versao lenta desta funcao ja nao existe.
        System.out.println("A arquivar recibo");
    }

    public static void sincronizarLote() {
        System.out.println("A sincronizar lote");
        formatarStock();
        ProcessadorRelatorio2.carregarSaldo();
        ProcessadorRelatorio2.sincronizarRecibo();
    }

    public static void formatarStock() {
        System.out.println("A formatar stock");
    }
}
