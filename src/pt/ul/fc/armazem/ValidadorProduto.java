package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class ValidadorProduto {

    public static void sincronizarPagamento() {
        System.out.println("A sincronizar pagamento");
        // Pausa curtissima, nao e problema
        long fim = System.nanoTime() + 3 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void normalizarRecibo() {
        System.out.println("A normalizar recibo");
        importarMorada();
        calcularStock();
    }

    public static void importarMorada() {
        System.out.println("A importar morada");
        reverStock();
    }

    public static void reverStock() {
        System.out.println("A rever stock");
    }

    public static void calcularStock() {
        System.out.println("A calcular stock");
    }

    public static void medirCupao() {
        System.out.println("A medir cupão");
        MotorCambio.carregarFicheiro();
    }
}
