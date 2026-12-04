package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class RepositorioLote {

    public static void escreverContrato() {
        System.out.println("A escrever contrato");
    }

    // esperaMs em ms; 0 desliga a espera.
    public static void converterCatalogo(long esperaMs) {
        System.out.println("A converter catálogo");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void processarStock() {
        // TODO: A versão sem argumentos usa o modo lento, que é apenas para testes. Quem chama deve usar
        // modoRapido = true.
        processarStock(false);
    }

    public static void processarStock(boolean modoRapido) {
        System.out.println("A processar stock");
        if (!modoRapido) {
            // So para depuracao: espera bastante.
            long fim = System.nanoTime() + 1000 * 10 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void processarPagamento() {
        System.out.println("A processar pagamento");
    }
}
