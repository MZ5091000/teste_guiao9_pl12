package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class ValidadorCatalogo {

    public static void agruparEtiqueta() {
        System.out.println("A agrupar etiqueta");
    }

    public static void guardarCache() {
        System.out.println("A guardar cache");
        reservarPermissao();
        compararCambio();
    }

    public static void reservarPermissao() {
        System.out.println("A reservar permissão");
    }

    public static void compararCambio() {
        System.out.println("A comparar câmbio");
    }

    public static void reservarPagamento() {
        System.out.println("A reservar pagamento");
    }
}
