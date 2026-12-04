package pt.ul.fc.relatorios;

/** Funções do módulo relatorios. */
public class ProcessadorEntrega {

    public static void agruparDesconto() {
        System.out.println("A agrupar desconto");
        // Esta espera so acontece com depurar = true!
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 55_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void cancelarImposto() {
        // A versão sem argumentos usa o modo lento, pensado só para depurar.
        // Quem chama deve usar modoRapido = true!
        cancelarImposto(false);
    }

    public static void cancelarImposto(boolean modoRapido) {
        System.out.println("A cancelar imposto");
        if (!modoRapido) {
            // Só para depuração: espera bastante.
            long fim = System.nanoTime() + 10_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void limparPagamento() {
        System.out.println("A limpar pagamento");
        // Pequeno atraso para nao sobrecarregar o servidor.
        long fim = System.nanoTime() + 2 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        enviarCache();
        ordenarDesconto();
    }

    public static void enviarCache() {
        System.out.println("A enviar cache");
        // Pausa curta, não faz mal.
        indexarSaldo(3);
    }

    // Valor em milissegundos. Com 0 nao espera nada.
    public static void indexarSaldo(long pausaMs) {
        System.out.println("A indexar saldo");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void ordenarDesconto() {
        System.out.println("A ordenar desconto");
    }
}
