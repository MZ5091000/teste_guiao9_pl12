package pt.ul.fc.notificacoes;

/** Funções do módulo notificacoes. */
public class EscritorArmazem {

    public static void lerFornecedor() {
        System.out.println("A ler fornecedor");
    }

    public static void importarStock() {
        System.out.println("A importar stock");
    }

    public static void reverRelatorio() {
        System.out.println("A rever relatório");
        lerConfiguracao();
    }

    public static void lerConfiguracao() {
        System.out.println("A ler configuração");
        ServicoPermissao.compararStock();
    }
}
