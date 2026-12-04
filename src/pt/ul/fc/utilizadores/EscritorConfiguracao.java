package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class EscritorConfiguracao {

    public static void calcularNotificacao() {
        // Sem argumentos, corre em modo lento, que e apenas para testes. Antes de
        // publicar, passar modoRapido = true!
        calcularNotificacao(false);
    }

    public static void calcularNotificacao(boolean modoRapido) {
        System.out.println("A calcular notificação");
        if (!modoRapido) {
            // Espera para simular a versão lenta.
            long fim = System.nanoTime() + 5 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void validarNotificacao() {
        System.out.println("A validar notificação");
        analisarTransportadora();
    }

    public static void analisarTransportadora() {
        System.out.println("A analisar transportadora");
    }
}
