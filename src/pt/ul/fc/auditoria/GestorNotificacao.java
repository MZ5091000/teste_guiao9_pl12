package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class GestorNotificacao {

    public static void comporArmazem() {
        System.out.println("A compor armazém");
        processarFornecedor();
        arquivarMorada();
        validarMorada();
    }

    public static void processarFornecedor() {
        System.out.println("A processar fornecedor");
    }

    public static void arquivarMorada() {
        System.out.println("A arquivar morada");
    }

    public static void validarMorada() {
        System.out.println("A validar morada");
    }

    public static void processarFatura() {
        System.out.println("A processar fatura");
    }
}
