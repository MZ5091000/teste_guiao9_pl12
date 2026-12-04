package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class EscritorPedido {

    public static void registarLote() {
        System.out.println("A registar lote");
        reservarRegisto();
        ValidadorCatalogo.agruparEtiqueta();
        ValidadorCatalogo.guardarCache();
        ValidadorCatalogo.reservarPagamento();
        AgenteEncomenda.importarInventario();
    }

    public static void reservarRegisto() {
        System.out.println("A reservar registo");
    }
}
