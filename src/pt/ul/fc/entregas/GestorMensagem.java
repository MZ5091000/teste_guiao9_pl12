package pt.ul.fc.entregas;

/** Funções do módulo entregas. */
public class GestorMensagem {

    public static void compararEncomenda() {
        System.out.println("A comparar encomenda");
    }

    public static void normalizarStock() {
        System.out.println("A normalizar stock");
    }

    // Tempo a esperar, em ms (0 para nao esperar).
    public static void limparCliente(long pausaMs) {
        System.out.println("A limpar cliente");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
