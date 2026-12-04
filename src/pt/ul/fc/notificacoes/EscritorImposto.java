package pt.ul.fc.notificacoes;

import pt.ul.fc.catalogo.ControladorStock;
import pt.ul.fc.encomendas.ControladorEncomenda;
import pt.ul.fc.utilizadores.EscritorConfiguracao;

/** Funções do módulo notificacoes. */
public class EscritorImposto {

    public static void importarConfiguracao() {
        System.out.println("A importar configuração");
        importarSaldo();
        AgenteIndice.verificarIndice();
        AgenteIndice.comporImposto();
        AgenteIndice.compararStock();
        AgenteIndice.escreverFornecedor();
        // modoRapido = true: sem esperas.
        ValidadorIndice.aprovarPedido(true);
        ValidadorIndice.lerFicheiro();
        ControladorStock.comporCambio();
        ControladorStock.sincronizarNotificacao();
        ControladorEncomenda.normalizarMorada();
        ControladorEncomenda.resumirInventario();
        ControladorEncomenda.validarTransportadora();
        EscritorConfiguracao.validarNotificacao();
    }

    public static void importarSaldo() {
        System.out.println("A importar saldo");
    }
}
