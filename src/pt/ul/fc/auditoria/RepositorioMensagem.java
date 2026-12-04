package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class RepositorioMensagem {

    public static void limparConfiguracao() {
        System.out.println("A limpar configuração");
        guardarEtiqueta();
    }

    public static void guardarEtiqueta() {
        System.out.println("A guardar etiqueta");
        atualizarEtiqueta();
        analisarImposto();
    }

    public static void atualizarEtiqueta() {
        System.out.println("A atualizar etiqueta");
    }

    public static void analisarImposto() {
        System.out.println("A analisar imposto");
    }

    public static void comporSessao() {
        System.out.println("A compor sessão");
        // so espera em modo de depuracao (desligado).
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 47 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void exportarNotificacao() {
        System.out.println("A exportar notificação");
    }
}
