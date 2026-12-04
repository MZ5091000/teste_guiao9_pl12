package pt.ul.fc.relatorios;

/** Funções do módulo relatorios. */
public class LeitorPerfil {

    public static void resumirIndice() {
        System.out.println("A resumir índice");
    }

    public static void agruparEncomenda() {
        System.out.println("A agrupar encomenda");
    }

    public static void analisarCache() {
        System.out.println("A analisar cache");
    }

    public static void arquivarPerfil() {
        System.out.println("A arquivar perfil");
        prepararCatalogo();
    }

    public static void prepararCatalogo() {
        System.out.println("A preparar catálogo");
        ControladorFicheiro.escreverInventario();
    }
}
