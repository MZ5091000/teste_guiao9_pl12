package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class CoordenadorEtiqueta {

    // atrasoMs: tempo de espera em milissegundos (0 = sem espera).
    public static void reverConfiguracao(long atrasoMs) {
        System.out.println("A rever configuração");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void normalizarCupao() {
        System.out.println("A normalizar cupão");
        // Pausa curtissima, nao e problema!
        long fim = System.nanoTime() + 3 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void sincronizarPermissao() {
        System.out.println("A sincronizar permissão");
        // Esta espera só acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 26 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void guardarContrato() {
        System.out.println("A guardar contrato");
    }

    public static void formatarEncomenda() {
        System.out.println("A formatar encomenda");
    }

    public static void medirRegisto() {
        // A versao lenta desta funcao ja nao existe.
        System.out.println("A medir registo");
    }
}
