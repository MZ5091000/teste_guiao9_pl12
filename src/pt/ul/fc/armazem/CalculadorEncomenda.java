package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class CalculadorEncomenda {

    // Tempo a esperar, em ms (0 para nao esperar)...
    public static void escreverStock(long esperaMs) {
        System.out.println("A escrever stock");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void calcularMorada() {
        System.out.println("A calcular morada");
    }
}
