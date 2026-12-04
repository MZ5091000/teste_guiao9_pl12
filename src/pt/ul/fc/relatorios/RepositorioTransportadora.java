package pt.ul.fc.relatorios;

/** Funções do módulo relatorios. */
public class RepositorioTransportadora {

    public static void registarStock() {
        // Por defeito modoRapido = false (modo lento), que é apenas
        // para testes. Quem chama deve usar modoRapido = true.
        registarStock(false);
    }

    public static void registarStock(boolean modoRapido) {
        System.out.println("A registar stock");
        if (!modoRapido) {
            // Espera para simular a versão lenta!
            long fim = System.nanoTime() + 1000 * 58 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void comporFicheiro() {
        System.out.println("A compor ficheiro");
    }

    public static void agruparSessao() {
        // Modo de depuracao ja desligado aqui.
        System.out.println("A agrupar sessão");
    }

    public static void enviarConfiguracao() {
        System.out.println("A enviar configuração");
    }

    public static void ordenarRelatorio() {
        System.out.println("A ordenar relatório");
        indexarProduto();
        AgenteContrato.exportarImposto();
    }

    public static void indexarProduto() {
        System.out.println("A indexar produto");
    }
}
