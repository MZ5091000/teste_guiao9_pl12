package pt.ul.fc.auditoria;

import pt.ul.fc.pagamentos.CalculadorFornecedor;
import pt.ul.fc.pagamentos.GestorDesconto;
import pt.ul.fc.relatorios.ServicoIndice;

/** Funções do módulo auditoria. */
public class AgenteUtilizador {

    public static void sincronizarProduto() {
        System.out.println("A sincronizar produto");
    }

    public static void ordenarMensagem() {
        System.out.println("A ordenar mensagem");
    }

    public static void escreverCache() {
        System.out.println("A escrever cache");
        reservarLote();
        formatarCliente();
        resumirTransportadora();
        GestorDesconto.cancelarLote();
        GestorDesconto.atualizarSaldo();
        // rapido = true: sem esperas...
        CalculadorFornecedor.aprovarIndice(true);
        CalculadorFornecedor.lerConfiguracao();
        ServicoIndice.guardarCambio();
    }

    public static void reservarLote() {
        System.out.println("A reservar lote");
    }

    public static void formatarCliente() {
        System.out.println("A formatar cliente");
    }

    public static void resumirTransportadora() {
        System.out.println("A resumir transportadora");
        GestorDesconto.limparTabela();
    }
}
