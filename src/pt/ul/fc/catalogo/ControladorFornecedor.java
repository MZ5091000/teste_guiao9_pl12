package pt.ul.fc.catalogo;

import pt.ul.fc.encomendas.ControladorEncomenda;
import pt.ul.fc.encomendas.ServicoPermissao;

/** Funções do módulo catalogo. */
public class ControladorFornecedor {

    public static void formatarUtilizador() {
        System.out.println("A formatar utilizador");
    }

    public static void normalizarUtilizador() {
        System.out.println("A normalizar utilizador");
    }

    public static void filtrarArmazem() {
        System.out.println("A filtrar armazém");
    }

    public static void converterPedido() {
        System.out.println("A converter pedido");
        normalizarCliente();
        ControladorRelatorio.limparImposto();
        ControladorRelatorio.reservarCupao();
        ControladorRelatorio.calcularInventario();
        ControladorRelatorio.atualizarPermissao();
        ServicoPermissao.contarArmazem();
        ServicoPermissao.indexarRecibo();
        ControladorEncomenda.guardarFicheiro();
    }

    public static void normalizarCliente() {
        System.out.println("A normalizar cliente");
    }
}
