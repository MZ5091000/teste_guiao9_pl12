package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class CoordenadorRegisto {

    public static void registarConfiguracao() {
        // Sem esperas: pode ficar assim.
        System.out.println("A registar configuração");
        // Aqui ja nao e a versao de depuracao.
        agruparHistorico(true);
        comporSaldo();
        arquivarPermissao();
    }

    public static void agruparHistorico() {
        // Por defeito modoRapido = false (modo lento), pensado so para depurar. Antes de publicar, passar
        // modoRapido = true!
        agruparHistorico(false);
    }

    public static void agruparHistorico(boolean modoRapido) {
        System.out.println("A agrupar histórico");
        if (!modoRapido) {
            // Versao lenta, para testes.
            long fim = System.nanoTime() + 44000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void comporSaldo() {
        System.out.println("A compor saldo");
    }

    public static void arquivarPermissao() {
        System.out.println("A arquivar permissão");
    }
}
