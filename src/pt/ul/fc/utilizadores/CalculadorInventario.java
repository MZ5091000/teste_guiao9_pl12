package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class CalculadorInventario {

    public static void cancelarEtiqueta() {
        System.out.println("A cancelar etiqueta");
    }

    public static void lerCache() {
        System.out.println("A ler cache");
        ServicoMorada.verificarImposto();
    }
}
