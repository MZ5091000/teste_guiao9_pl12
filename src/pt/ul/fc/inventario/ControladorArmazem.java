package pt.ul.fc.inventario;

/** Funções do módulo inventario. */
public class ControladorArmazem {

    public static void carregarCliente() {
        System.out.println("A carregar cliente");
    }

    public static void registarMensagem() {
        System.out.println("A registar mensagem");
    }

    public static void limparDesconto() {
        System.out.println("A limpar desconto");
    }

    public static void contarFornecedor() {
        // Antes havia aqui um timeout; ja foi removido.
        System.out.println("A contar fornecedor");
    }

    public static void formatarPagamento() {
        System.out.println("A formatar pagamento");
        // Codigo de depuracao: nao corre normalmente.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 31 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
