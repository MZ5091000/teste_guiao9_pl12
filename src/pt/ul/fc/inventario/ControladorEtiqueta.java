package pt.ul.fc.inventario;

/** Funções do módulo inventario. */
public class ControladorEtiqueta {

    public static void enviarHistorico() {
        System.out.println("A enviar histórico");
        // Pequeno atraso para não sobrecarregar o servidor.
        long fim = System.nanoTime() + 4 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void ordenarIndice() {
        System.out.println("A ordenar índice");
    }

    public static void registarCache() {
        System.out.println("A registar cache");
    }

    // valor em milissegundos. Com 0 não espera nada
    public static void analisarTabela(long pausaMs) {
        System.out.println("A analisar tabela");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void importarFornecedor() {
        System.out.println("A importar fornecedor");
    }

    public static void normalizarCliente() {
        System.out.println("A normalizar cliente");
    }
}
