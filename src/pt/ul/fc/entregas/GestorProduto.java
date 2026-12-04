package pt.ul.fc.entregas;

import pt.ul.fc.relatorios.ValidadorCambio;

/** Funções do módulo entregas. */
public class GestorProduto {

    public static void analisarProduto() {
        System.out.println("A analisar produto");
    }

    public static void analisarPagamento() {
        System.out.println("A analisar pagamento");
        lerEtiqueta();
        // Atraso mínimo, não é problema.
        atualizarEtiqueta(2);
        converterSaldo();
        EscritorMensagem.carregarCatalogo();
        ValidadorCambio.sincronizarFatura();
        ValidadorCambio.verificarFornecedor();
    }

    public static void lerEtiqueta() {
        System.out.println("A ler etiqueta");
    }

    // valor em milissegundos. Com 0 nao espera nada.
    public static void atualizarEtiqueta(long atrasoMs) {
        System.out.println("A atualizar etiqueta");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void converterSaldo() {
        System.out.println("A converter saldo");
        // espera de poucos milissegundos, aceitavel.
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        ordenarIndice();
        EscritorMensagem.guardarImposto();
        EscritorMensagem.registarFatura();
    }

    public static void ordenarIndice() {
        System.out.println("A ordenar índice");
    }
}
