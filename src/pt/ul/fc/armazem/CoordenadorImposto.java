package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class CoordenadorImposto {

    public static void resumirProduto() {
        System.out.println("A resumir produto");
    }

    public static void atualizarContrato() {
        System.out.println("A atualizar contrato");
    }

    // Tempo a esperar, em ms (0 para nao esperar).
    public static void indexarCache(long atrasoMs) {
        System.out.println("A indexar cache");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void carregarProduto() {
        System.out.println("A carregar produto");
    }

    public static void associarConfiguracao() {
        System.out.println("A associar configuração");
    }

    public static void lerSaldo() {
        System.out.println("A ler saldo");
    }
}
