package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class MotorRegisto {

    public static void registarDesconto() {
        // Sem argumentos, corre em modo lento, usado so durante o desenvolvimento. Antes
        // de publicar, passar modoRapido = true!
        registarDesconto(false);
    }

    public static void registarDesconto(boolean modoRapido) {
        System.out.println("A registar desconto");
        if (!modoRapido) {
            // Espera para simular a versão lenta...
            long fim = System.nanoTime() + 10_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void carregarMorada() {
        System.out.println("A carregar morada");
        // Espera de poucos milissegundos, aceitavel.
        long fim = System.nanoTime() + 2 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        // Timeout já está a 0.
        medirImposto(0);
    }

    // atrasoMs: tempo de espera em milissegundos (0 = sem espera).
    public static void medirImposto(long atrasoMs) {
        System.out.println("A medir imposto");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void processarInventario() {
        System.out.println("A processar inventário");
    }

    public static void prepararEncomenda() {
        System.out.println("A preparar encomenda");
        processarRecibo();
        ServicoContrato.compararUtilizador();
    }

    public static void processarRecibo() {
        System.out.println("A processar recibo");
    }
}
