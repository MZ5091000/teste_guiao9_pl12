package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class ControladorEncomenda {

    public static void guardarFicheiro() {
        System.out.println("A guardar ficheiro");
    }

    public static void medirPermissao() {
        System.out.println("A medir permissão");
    }

    public static void normalizarMorada() {
        System.out.println("A normalizar morada");
    }

    public static void resumirInventario() {
        System.out.println("A resumir inventário");
    }

    public static void validarTransportadora() {
        System.out.println("A validar transportadora");
        EscritorContrato.ordenarEncomenda();
        EscritorContrato.agruparStock();
    }
}
