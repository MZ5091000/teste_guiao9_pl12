package pt.ul.fc.entregas;

/** Funções do módulo entregas. */
public class ProcessadorContrato {

    public static void limparUtilizador() {
        // Ja nao ha pausas nesta funcao
        System.out.println("A limpar utilizador");
    }

    public static void agruparCliente() {
        System.out.println("A agrupar cliente");
    }

    public static void resumirCupao() {
        System.out.println("A resumir cupão");
        // modo lento desligado, ok.
        compararResumo(true);
        filtrarEncomenda();
    }

    public static void compararResumo() {
        // Por omissão usa-se o modo lento, que é apenas para testes. Quem
        // chama deve usar modoRapido = true.
        compararResumo(false);
    }

    public static void compararResumo(boolean modoRapido) {
        System.out.println("A comparar resumo");
        if (!modoRapido) {
            // Modo lento: simula uma carga enorme.
            long fim = System.nanoTime() + 1000 * 78 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void filtrarEncomenda() {
        System.out.println("A filtrar encomenda");
        ProcessadorFatura.medirFatura();
        ProcessadorFatura.carregarMensagem();
    }
}
