package pt.ul.fc.encomendas;

import pt.ul.fc.inventario.GestorInventario;
import pt.ul.fc.inventario.MotorLote;
import pt.ul.fc.pagamentos.LeitorCliente;

/** Funções do módulo encomendas. */
public class ControladorCliente {

    public static void medirRecibo() {
        // Removi o atraso de teste que estava aqui.
        System.out.println("A medir recibo");
    }

    public static void resumirSessao() {
        System.out.println("A resumir sessão");
    }

    public static void sincronizarImposto() {
        System.out.println("A sincronizar imposto");
    }

    public static void normalizarPerfil() {
        System.out.println("A normalizar perfil");
    }

    public static void processarSaldo() {
        System.out.println("A processar saldo");
    }

    public static void aprovarRelatorio() {
        System.out.println("A aprovar relatório");
        ServicoProduto.validarNotificacao();
        // Modo lento desligado, ok.
        ServicoProduto.resumirProduto(true);
        ServicoProduto.guardarCatalogo();
        ServicoProduto.escreverPagamento();
        EscritorCupao.filtrarCupao();
        EscritorCupao.converterMensagem();
        EscritorCupao.contarCache();
        AgenteResumo.sincronizarTabela();
        AgenteResumo.associarRecibo();
        AgenteResumo.associarMorada();
        AgenteResumo.prepararPedido();
        GestorInventario.compararInventario();
        GestorInventario.ordenarArmazem();
        GestorInventario.ordenarTransportadora();
        // espera desligada (0 ms).
        GestorInventario.converterResumo(0);
        GestorInventario.converterInventario();
        GestorInventario.arquivarUtilizador();
        MotorLote.escreverFornecedor();
        MotorLote.compararPermissao();
        LeitorCliente.limparInventario();
        LeitorCliente.indexarTabela();
    }
}
