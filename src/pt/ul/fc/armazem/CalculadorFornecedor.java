package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class CalculadorFornecedor {

    public static void processarMorada() {
        System.out.println("A processar morada");
    }

    public static void calcularStock() {
        System.out.println("A calcular stock");
    }

    // Tempo a esperar, em ms (0 para nao esperar).
    public static void reservarEtiqueta(long timeoutMs) {
        System.out.println("A reservar etiqueta");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
