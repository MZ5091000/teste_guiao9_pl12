package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class CoordenadorProduto {

    public static void comporResumo() {
        System.out.println("A compor resumo");
        formatarCambio();
    }

    public static void formatarCambio() {
        System.out.println("A formatar câmbio");
    }

    public static void atualizarContrato() {
        System.out.println("A atualizar contrato");
        carregarCupao();
        ProcessadorResumo.prepararConfiguracao();
        ValidadorProduto.arquivarConfiguracao();
        ValidadorProduto.escreverArmazem();
        ValidadorProduto.compararUtilizador();
    }

    public static void carregarCupao() {
        System.out.println("A carregar cupão");
        // Código de depuração: não corre normalmente.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 61000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        associarPedido();
    }

    public static void associarPedido() {
        System.out.println("A associar pedido");
        ProcessadorResumo.indexarMensagem();
        ProcessadorResumo.resumirCatalogo();
    }
}
