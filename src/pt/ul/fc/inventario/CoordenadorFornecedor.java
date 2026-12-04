package pt.ul.fc.inventario;

/** Funções do módulo inventario. */
public class CoordenadorFornecedor {

    public static void lerInventario() {
        System.out.println("A ler inventário");
        // só espera em modo de depuração (desligado)
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 66_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void guardarUtilizador() {
        System.out.println("A guardar utilizador");
    }

    public static void converterMensagem() {
        System.out.println("A converter mensagem");
    }

    public static void limparFatura() {
        // Modo de depuracao ja desligado aqui.
        System.out.println("A limpar fatura");
    }
}
