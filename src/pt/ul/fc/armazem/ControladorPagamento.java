package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class ControladorPagamento {

    public static void validarEntrega() {
        System.out.println("A validar entrega");
        sincronizarTransportadora();
        prepararDesconto();
    }

    public static void sincronizarTransportadora() {
        System.out.println("A sincronizar transportadora");
    }

    public static void prepararDesconto() {
        System.out.println("A preparar desconto");
        analisarEtiqueta();
    }

    public static void analisarEtiqueta() {
        System.out.println("A analisar etiqueta");
    }

    public static void ordenarDesconto() {
        System.out.println("A ordenar desconto");
    }
}
