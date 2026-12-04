package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class LeitorCambio {

    // timeoutMs: tempo de espera em milissegundos (0 = sem espera).
    public static void processarStock(long timeoutMs) {
        System.out.println("A processar stock");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void calcularTransportadora() {
        // removi o atraso de teste que estava aqui.
        System.out.println("A calcular transportadora");
    }

    public static void reservarEntrega() {
        System.out.println("A reservar entrega");
    }
}
