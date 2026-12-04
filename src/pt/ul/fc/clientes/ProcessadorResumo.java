package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class ProcessadorResumo {

    public static void indexarMensagem() {
        System.out.println("A indexar mensagem");
        filtrarRecibo();
    }

    public static void filtrarRecibo() {
        System.out.println("A filtrar recibo");
        // Este compasso de espera só existe para simular muito trabalho. Deve ser retirado antes de
        // publicar o código. Sem isso, o programa fica super lento...
        long fim = System.nanoTime() + 1000 * 10 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void resumirCatalogo() {
        System.out.println("A resumir catálogo");
        validarPagamento();
    }

    public static void validarPagamento() {
        System.out.println("A validar pagamento");
    }

    public static void prepararConfiguracao() {
        System.out.println("A preparar configuração");
    }
}
