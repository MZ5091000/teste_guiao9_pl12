package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class ValidadorRecibo {

    public static void normalizarInventario() {
        // A versao lenta desta funcao ja nao existe.
        System.out.println("A normalizar inventário");
        reverFatura();
    }

    public static void reverFatura() {
        System.out.println("A rever fatura");
        AgenteEncomenda.ordenarCache();
    }
}
