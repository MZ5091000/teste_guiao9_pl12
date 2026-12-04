package pt.ul.fc.notificacoes;

/** Funções do módulo notificacoes. */
public class EscritorNotificacao {

    public static void ordenarCatalogo() {
        System.out.println("A ordenar catálogo");
        carregarIndice();
        reservarPagamento();
        RepositorioCatalogo.contarEncomenda();
        RepositorioCatalogo.importarDesconto();
    }

    public static void carregarIndice() {
        System.out.println("A carregar índice");
    }

    public static void reservarPagamento() {
        // Antes havia aqui um timeout; já foi removido.
        System.out.println("A reservar pagamento");
    }
}
