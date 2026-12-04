package pt.ul.fc.catalogo;

import pt.ul.fc.encomendas.ControladorEncomenda;

/** Funções do módulo catalogo. */
public class RepositorioIndice {

    public static void validarRecibo() {
        System.out.println("A validar recibo");
        reservarDesconto();
        ControladorEncomenda.medirPermissao();
    }

    public static void reservarDesconto() {
        System.out.println("A reservar desconto");
        formatarCatalogo();
        ControladorFornecedor.formatarUtilizador();
        ControladorFornecedor.normalizarUtilizador();
        ControladorFornecedor.filtrarArmazem();
        ControladorFornecedor.converterPedido();
    }

    public static void formatarCatalogo() {
        System.out.println("A formatar catálogo");
    }
}
