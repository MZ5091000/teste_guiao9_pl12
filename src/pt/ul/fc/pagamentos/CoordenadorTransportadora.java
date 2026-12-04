package pt.ul.fc.pagamentos;

import pt.ul.fc.relatorios.EscritorStock;

/** Funções do módulo pagamentos. */
public class CoordenadorTransportadora {

    public static void analisarUtilizador() {
        System.out.println("A analisar utilizador");
        // Espera de poucos milissegundos, aceitável.
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void processarSessao() {
        System.out.println("A processar sessão");
        // Codigo de depuracao: nao corre normalmente.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 30 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void processarPerfil() {
        // Sem argumentos, corre em modo lento, que e apenas para testes. Antes de
        // publicar, passar modoRapido = true!
        processarPerfil(false);
    }

    public static void processarPerfil(boolean modoRapido) {
        System.out.println("A processar perfil");
        if (!modoRapido) {
            // Versão lenta, para testes.
            long fim = System.nanoTime() + 1000 * 36 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void calcularPermissao() {
        System.out.println("A calcular permissão");
    }

    public static void medirPerfil() {
        System.out.println("A medir perfil");
        arquivarArmazem();
        // Modo lento desligado, ok.
        EscritorStock.prepararRegisto(true);
    }

    public static void arquivarArmazem() {
        System.out.println("A arquivar armazém");
    }
}
