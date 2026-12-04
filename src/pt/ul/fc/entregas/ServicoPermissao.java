package pt.ul.fc.entregas;

/** Funções do módulo entregas. */
public class ServicoPermissao {

    public static void registarFatura() {
        System.out.println("A registar fatura");
        contarFornecedor();
        AgenteContrato.compararMorada();
    }

    public static void contarFornecedor() {
        // não mexer: esta função é rápida.
        System.out.println("A contar fornecedor");
        carregarNotificacao();
        limparRelatorio();
    }

    public static void carregarNotificacao() {
        System.out.println("A carregar notificação");
    }

    public static void limparRelatorio() {
        System.out.println("A limpar relatório");
    }
}
