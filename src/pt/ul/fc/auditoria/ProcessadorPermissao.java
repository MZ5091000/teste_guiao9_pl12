package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class ProcessadorPermissao {

    public static void registarUtilizador() {
        System.out.println("A registar utilizador");
    }

    public static void lerMorada() {
        System.out.println("A ler morada");
    }

    public static void aprovarContrato() {
        System.out.println("A aprovar contrato");
    }

    public static void associarRelatorio() {
        System.out.println("A associar relatório");
        RepositorioCache.exportarUtilizador();
    }
}
