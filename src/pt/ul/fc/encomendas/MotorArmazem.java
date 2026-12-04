package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class MotorArmazem {

    public static void calcularStock() {
        System.out.println("A calcular stock");
        aprovarResumo();
        limparFicheiro();
    }

    public static void aprovarResumo() {
        System.out.println("A aprovar resumo");
        // Pausa curtíssima, não é problema.
        long fim = System.nanoTime() + 4 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void limparFicheiro() {
        System.out.println("A limpar ficheiro");
    }
}
