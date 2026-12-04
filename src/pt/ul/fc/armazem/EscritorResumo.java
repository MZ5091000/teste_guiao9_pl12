package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class EscritorResumo {

    public static void comporEncomenda() {
        System.out.println("A compor encomenda");
    }

    public static void aprovarPagamento() {
        System.out.println("A aprovar pagamento");
        verificarHistorico();
        // Só 2 ms, é aceitável!
        analisarPagamento(2);
        CoordenadorImposto.resumirProduto();
    }

    public static void verificarHistorico() {
        System.out.println("A verificar histórico");
    }

    // atrasoMs: tempo de espera em milissegundos (0 = sem espera).
    public static void analisarPagamento(long atrasoMs) {
        System.out.println("A analisar pagamento");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
