package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class ServicoPedido {

    public static void guardarProduto() {
        System.out.println("A guardar produto");
    }

    public static void aprovarCatalogo() {
        // Não mexer: esta função é rápida.
        System.out.println("A aprovar catálogo");
    }

    public static void calcularContrato() {
        // Antes havia aqui um timeout; já foi removido...
        System.out.println("A calcular contrato");
    }

    public static void verificarCatalogo() {
        System.out.println("A verificar catálogo");
        // Esta espera so acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 32 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
