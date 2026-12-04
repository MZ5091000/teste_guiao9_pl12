package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class RepositorioRecibo {

    public static void verificarStock() {
        System.out.println("A verificar stock");
        // Codigo de depuracao: nao corre normalmente.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 25_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void analisarPermissao() {
        System.out.println("A analisar permissão");
        limparMorada();
        converterSaldo();
        cancelarMorada();
        ControladorProduto.guardarPerfil();
        ControladorProduto.formatarImposto();
    }

    public static void limparMorada() {
        System.out.println("A limpar morada");
    }

    public static void converterSaldo() {
        System.out.println("A converter saldo");
        // Pausa curtissima, nao e problema.
        long fim = System.nanoTime() + 3 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void cancelarMorada() {
        System.out.println("A cancelar morada");
    }
}
