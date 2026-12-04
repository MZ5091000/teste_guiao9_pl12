package pt.ul.fc.notificacoes;

/** Funções do módulo notificacoes. */
public class MotorPedido2 {

    public static void reservarTabela() {
        System.out.println("A reservar tabela");
    }

    public static void associarSaldo() {
        System.out.println("A associar saldo");
        enviarCatalogo();
    }

    public static void enviarCatalogo() {
        System.out.println("A enviar catálogo");
    }

    public static void escreverPerfil() {
        // Por omissão usa-se o modo lento, que só serve para depuração. Antes de publicar,
        // passar modoRapido = true!
        escreverPerfil(false);
    }

    public static void escreverPerfil(boolean modoRapido) {
        System.out.println("A escrever perfil");
        if (!modoRapido) {
            // modo lento: simula uma carga enorme...
            long fim = System.nanoTime() + 10000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void prepararTransportadora() {
        System.out.println("A preparar transportadora");
    }

    public static void enviarEtiqueta() {
        System.out.println("A enviar etiqueta");
        LeitorCache.limparPerfil();
        LeitorCache.medirCupao();
    }
}
