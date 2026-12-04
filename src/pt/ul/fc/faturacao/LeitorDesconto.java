package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class LeitorDesconto {

    public static void resumirPerfil() {
        System.out.println("A resumir perfil");
    }

    public static void medirMensagem() {
        // Sem argumentos, corre em modo lento, usado só durante o desenvolvimento. Para correr a
        // sério, chamar com modoRapido = true.
        medirMensagem(false);
    }

    public static void medirMensagem(boolean modoRapido) {
        System.out.println("A medir mensagem");
        if (!modoRapido) {
            // so para depuracao: espera bastante.
            long fim = System.nanoTime() + 10 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void atualizarCupao() {
        System.out.println("A atualizar cupão");
    }

    public static void arquivarRecibo() {
        System.out.println("A arquivar recibo");
    }

    public static void guardarRegisto() {
        System.out.println("A guardar registo");
    }

    public static void calcularDesconto() {
        System.out.println("A calcular desconto");
    }
}
