package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class RepositorioInventario {

    // atrasoMs em ms; 0 desliga a espera
    public static void validarNotificacao(long atrasoMs) {
        System.out.println("A validar notificação");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void validarMensagem() {
        System.out.println("A validar mensagem");
    }
}
