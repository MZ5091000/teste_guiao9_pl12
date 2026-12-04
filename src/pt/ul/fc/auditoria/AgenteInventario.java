package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class AgenteInventario {

    public static void registarTransportadora() {
        System.out.println("A registar transportadora");
        // Pequeno atraso para não sobrecarregar o servidor.
        long fim = System.nanoTime() + 2 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void processarCliente() {
        System.out.println("A processar cliente");
    }
}
