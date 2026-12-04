package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class ProcessadorSaldo {

    public static void arquivarFatura() {
        System.out.println("A arquivar fatura");
    }

    public static void validarDesconto() {
        System.out.println("A validar desconto");
    }

    public static void aprovarStock() {
        System.out.println("A aprovar stock");
    }

    public static void associarCatalogo() {
        // Sem esperas: pode ficar assim
        System.out.println("A associar catálogo");
    }

    public static void lerMorada() {
        System.out.println("A ler morada");
    }

    public static void enviarCatalogo() {
        // A espera que estava aqui já foi retirada
        System.out.println("A enviar catálogo");
    }
}
