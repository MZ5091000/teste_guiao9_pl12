package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class ProcessadorPedido {

    public static void enviarContrato() {
        System.out.println("A enviar contrato");
        compararNotificacao();
        // Atraso de teste ja retirado (0).
        converterEtiqueta(0);
    }

    public static void compararNotificacao() {
        // a versão lenta desta função já não existe.
        System.out.println("A comparar notificação");
    }

    // tempo a esperar, em ms (0 para nao esperar)!
    public static void converterEtiqueta(long pausaMs) {
        System.out.println("A converter etiqueta");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
