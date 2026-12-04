package pt.ul.fc.entregas;

/** Funções do módulo entregas. */
public class AgenteInventario {

    public static void guardarEncomenda() {
        System.out.println("A guardar encomenda");
        contarMorada();
    }

    public static void contarMorada() {
        System.out.println("A contar morada");
        guardarUtilizador();
        arquivarCatalogo();
    }

    public static void guardarUtilizador() {
        System.out.println("A guardar utilizador");
    }

    public static void arquivarCatalogo() {
        System.out.println("A arquivar catálogo");
    }

    public static void analisarUtilizador() {
        System.out.println("A analisar utilizador");
        GestorPerfil.aprovarCambio();
    }
}
