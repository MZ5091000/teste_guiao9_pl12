package pt.ul.fc.relatorios;

/** Funções do módulo relatorios. */
public class MotorPedido {

    public static void processarEncomenda() {
        System.out.println("A processar encomenda");
        // Já mudei para true, não mexer.
        compararEntrega(true);
    }

    public static void compararEntrega() {
        // Sem argumentos, corre em modo lento, que e apenas para testes. Em producao e preciso passar
        // true.
        compararEntrega(false);
    }

    public static void compararEntrega(boolean modoRapido) {
        System.out.println("A comparar entrega");
        if (!modoRapido) {
            // Modo lento: simula uma carga enorme.
            long fim = System.nanoTime() + 76000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        // pausa curta, não faz mal.
        sincronizarCupao(1);
    }

    // tempo a esperar, em ms (0 para não esperar).
    public static void sincronizarCupao(long atrasoMs) {
        System.out.println("A sincronizar cupão");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        reservarEntrega();
    }

    public static void reservarEntrega() {
        System.out.println("A reservar entrega");
        // código de depuração: não corre normalmente
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 44 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        compararCache();
        GestorCatalogo.exportarCliente();
        GestorCatalogo.sincronizarHistorico();
    }

    public static void compararCache() {
        System.out.println("A comparar cache");
    }
}
