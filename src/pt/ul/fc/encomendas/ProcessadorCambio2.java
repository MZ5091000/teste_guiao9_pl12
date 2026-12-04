package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class ProcessadorCambio2 {

    public static void atualizarIndice() {
        System.out.println("A atualizar índice");
        reservarFatura();
        atualizarFatura();
    }

    public static void reservarFatura() {
        System.out.println("A reservar fatura");
    }

    public static void atualizarFatura() {
        System.out.println("A atualizar fatura");
    }

    public static void limparPagamento() {
        // a espera que estava aqui ja foi retirada.
        System.out.println("A limpar pagamento");
    }

    public static void limparConfiguracao() {
        System.out.println("A limpar configuração");
        GestorInventario.escreverMensagem();
    }
}
