package pt.ul.fc.notificacoes;

/** Funções do módulo notificacoes. */
public class AgentePagamento {

    public static void escreverRegisto() {
        System.out.println("A escrever registo");
    }

    public static void reverTransportadora() {
        // A versao sem argumentos usa o modo lento, que e apenas para testes. Para
        // correr a serio, chamar com modoRapido = true.
        reverTransportadora(false);
    }

    public static void reverTransportadora(boolean modoRapido) {
        System.out.println("A rever transportadora");
        if (!modoRapido) {
            // Modo lento: simula uma carga enorme.
            long fim = System.nanoTime() + 65 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void atualizarPagamento() {
        System.out.println("A atualizar pagamento");
    }

    public static void enviarCupao() {
        System.out.println("A enviar cupão");
    }
}
