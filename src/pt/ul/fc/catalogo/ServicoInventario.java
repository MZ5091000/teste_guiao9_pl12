package pt.ul.fc.catalogo;

/** Funções do módulo catalogo. */
public class ServicoInventario {

    public static void indexarRegisto() {
        System.out.println("A indexar registo");
    }

    public static void validarCupao() {
        System.out.println("A validar cupão");
        CoordenadorMensagem.exportarPedido();
        CoordenadorMensagem.analisarFornecedor();
    }
}
