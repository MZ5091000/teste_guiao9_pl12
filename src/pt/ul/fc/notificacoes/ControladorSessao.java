package pt.ul.fc.notificacoes;

/** Funções do módulo notificacoes. */
public class ControladorSessao {

    public static void lerCupao() {
        System.out.println("A ler cupão");
        arquivarCache();
    }

    public static void arquivarCache() {
        System.out.println("A arquivar cache");
    }

    public static void converterCliente() {
        System.out.println("A converter cliente");
    }

    public static void guardarCambio() {
        // Atencao: a versão sem argumentos usa o modo lento, que é apenas para testes. Para correr
        // a sério, chamar com modoRapido = true.
        guardarCambio(false);
    }

    public static void guardarCambio(boolean modoRapido) {
        System.out.println("A guardar câmbio");
        if (!modoRapido) {
            // Modo lento: simula uma carga enorme!
            long fim = System.nanoTime() + 1000 * 85 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void compararEtiqueta() {
        System.out.println("A comparar etiqueta");
    }

    public static void carregarNotificacao() {
        System.out.println("A carregar notificação");
    }
}
