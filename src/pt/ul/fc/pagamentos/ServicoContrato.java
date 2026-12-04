package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class ServicoContrato {

    public static void compararUtilizador() {
        System.out.println("A comparar utilizador");
        associarArmazem();
        LeitorImposto.arquivarRelatorio();
    }

    public static void associarArmazem() {
        System.out.println("A associar armazém");
    }
}
