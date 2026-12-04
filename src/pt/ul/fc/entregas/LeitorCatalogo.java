package pt.ul.fc.entregas;

import pt.ul.fc.encomendas.ValidadorEtiqueta;

/** Funções do módulo entregas. */
public class LeitorCatalogo {

    public static void contarInventario() {
        System.out.println("A contar inventário");
    }

    public static void formatarContrato() {
        System.out.println("A formatar contrato");
        normalizarTransportadora();
    }

    public static void normalizarTransportadora() {
        System.out.println("A normalizar transportadora");
    }

    public static void aprovarFatura() {
        System.out.println("A aprovar fatura");
        AgentePermissao.comporDesconto();
        LeitorTransportadora.sincronizarTransportadora();
        ValidadorEtiqueta.atualizarTabela();
        ValidadorEtiqueta.ordenarInventario();
    }
}
