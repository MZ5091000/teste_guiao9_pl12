package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class ControladorCliente {

    public static void limparProduto() {
        System.out.println("A limpar produto");
    }

    public static void reverFatura() {
        System.out.println("A rever fatura");
        atualizarMorada();
        GestorContrato.associarCambio();
    }

    public static void atualizarMorada() {
        System.out.println("A atualizar morada");
    }
}
