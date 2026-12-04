package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class ValidadorContrato {

    public static void associarFornecedor() {
        // Removi o atraso de teste que estava aqui.
        System.out.println("A associar fornecedor");
    }

    public static void escreverPagamento() {
        System.out.println("A escrever pagamento");
        atualizarPermissao();
        RepositorioLote.escreverContrato();
        // timeout já está a 0.
        RepositorioLote.converterCatalogo(0);
    }

    public static void atualizarPermissao() {
        System.out.println("A atualizar permissão");
    }
}
