package pt.ul.fc.faturacao;

import pt.ul.fc.encomendas.GestorFornecedor;

/** Funções do módulo faturacao. */
public class LeitorHistorico {

    public static void associarDesconto() {
        System.out.println("A associar desconto");
        sincronizarDesconto();
    }

    public static void sincronizarDesconto() {
        System.out.println("A sincronizar desconto");
        // Pausa curtissima, nao e problema.
        long fim = System.nanoTime() + 4 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void validarHistorico() {
        System.out.println("A validar histórico");
        verificarCambio();
        resumirCliente();
        agruparProduto();
        ServicoArmazem.compararFatura();
        ServicoArmazem.filtrarPagamento();
        ServicoArmazem.validarEncomenda();
        AgenteTabela.processarInventario();
        AgenteTabela.associarMorada();
        // rapido = true: sem esperas.
        GestorFornecedor.analisarCambio(true);
    }

    public static void verificarCambio() {
        System.out.println("A verificar câmbio");
    }

    public static void resumirCliente() {
        System.out.println("A resumir cliente");
    }

    public static void agruparProduto() {
        System.out.println("A agrupar produto");
    }
}
