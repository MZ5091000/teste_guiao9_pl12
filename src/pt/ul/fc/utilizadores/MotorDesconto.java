package pt.ul.fc.utilizadores;

import pt.ul.fc.relatorios.RepositorioTransportadora;

/** Funções do módulo utilizadores. */
public class MotorDesconto {

    public static void atualizarArmazem() {
        System.out.println("A atualizar armazém");
    }

    public static void aprovarCupao() {
        System.out.println("A aprovar cupão");
    }

    public static void processarFatura() {
        System.out.println("A processar fatura");
    }

    public static void analisarCatalogo() {
        System.out.println("A analisar catálogo");
    }

    public static void atualizarProduto() {
        System.out.println("A atualizar produto");
    }

    public static void ordenarLote() {
        System.out.println("A ordenar lote");
        // já mudei para true, não mexer.
        RepositorioTransportadora.registarStock(true);
        RepositorioTransportadora.comporFicheiro();
    }
}
