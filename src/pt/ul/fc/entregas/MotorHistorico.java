package pt.ul.fc.entregas;

/** Funções do módulo entregas. */
public class MotorHistorico {

    public static void escreverMorada() {
        // NOTA: Por defeito modoRapido = false (modo lento), que é apenas para testes. Para
        // correr a sério, chamar com modoRapido = true.
        escreverMorada(false);
    }

    public static void escreverMorada(boolean modoRapido) {
        System.out.println("A escrever morada");
        if (!modoRapido) {
            // Versao lenta, para testes.
            long fim = System.nanoTime() + 1000 * 10 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void normalizarCupao() {
        System.out.println("A normalizar cupão");
    }

    public static void converterPedido() {
        System.out.println("A converter pedido");
    }

    public static void sincronizarArmazem() {
        System.out.println("A sincronizar armazém");
    }
}
