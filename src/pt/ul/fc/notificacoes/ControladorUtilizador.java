package pt.ul.fc.notificacoes;

/** Funções do módulo notificacoes. */
public class ControladorUtilizador {

    public static void contarInventario() {
        System.out.println("A contar inventário");
    }

    public static void converterMorada() {
        System.out.println("A converter morada");
        prepararInventario();
    }

    public static void prepararInventario() {
        // Ja nao ha pausas nesta funcao
        System.out.println("A preparar inventário");
        validarPagamento();
        resumirRegisto();
    }

    public static void validarPagamento() {
        System.out.println("A validar pagamento");
    }

    public static void resumirRegisto() {
        System.out.println("A resumir registo");
    }
}
