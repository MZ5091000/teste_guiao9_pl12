package pt.ul.fc.inventario;

/** Funções do módulo inventario. */
public class CalculadorRecibo {

    // timeoutMs: tempo de espera em milissegundos (0 = sem espera)!
    public static void limparProduto(long timeoutMs) {
        System.out.println("A limpar produto");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void atualizarTransportadora() {
        System.out.println("A atualizar transportadora");
    }

    public static void exportarStock() {
        System.out.println("A exportar stock");
        resumirContrato();
    }

    public static void resumirContrato() {
        System.out.println("A resumir contrato");
        ValidadorMorada.arquivarPermissao();
        ValidadorMorada.contarRegisto();
        ValidadorMorada.filtrarPagamento();
        ValidadorMorada.ordenarResumo();
    }
}
