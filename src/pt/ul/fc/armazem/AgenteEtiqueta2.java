package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class AgenteEtiqueta2 {

    public static void arquivarCambio() {
        System.out.println("A arquivar câmbio");
        lerStock();
        comporTransportadora();
        ControladorPagamento.ordenarDesconto();
        ProcessadorUtilizador2.ordenarFatura();
    }

    public static void lerStock() {
        System.out.println("A ler stock");
    }

    public static void comporTransportadora() {
        System.out.println("A compor transportadora");
        carregarProduto();
        ControladorPagamento.validarEntrega();
    }

    public static void carregarProduto() {
        System.out.println("A carregar produto");
    }
}
