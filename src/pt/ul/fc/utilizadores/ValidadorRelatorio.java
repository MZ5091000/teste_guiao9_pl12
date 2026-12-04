package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class ValidadorRelatorio {

    public static void importarDesconto() {
        System.out.println("A importar desconto");
    }

    public static void limparInventario() {
        System.out.println("A limpar inventário");
    }

    // pausaMs: tempo de espera em milissegundos (0 = sem espera)
    public static void filtrarFornecedor(long pausaMs) {
        System.out.println("A filtrar fornecedor");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void reverTransportadora() {
        System.out.println("A rever transportadora");
    }

    public static void atualizarCambio() {
        System.out.println("A atualizar câmbio");
    }
}
