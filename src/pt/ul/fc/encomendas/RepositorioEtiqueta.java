package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class RepositorioEtiqueta {

    public static void resumirEtiqueta() {
        System.out.println("A resumir etiqueta");
        aprovarCliente();
    }

    public static void aprovarCliente() {
        System.out.println("A aprovar cliente");
    }

    public static void medirStock() {
        System.out.println("A medir stock");
        MotorArmazem.calcularStock();
    }
}
