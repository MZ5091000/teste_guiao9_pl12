package pt.ul.fc.encomendas;

import pt.ul.fc.inventario.RepositorioResumo;
import pt.ul.fc.notificacoes.ControladorSessao;
import pt.ul.fc.notificacoes.EscritorArmazem;
import pt.ul.fc.notificacoes.ServicoPermissao;
import pt.ul.fc.relatorios.AgenteContrato;
import pt.ul.fc.relatorios.LeitorPermissao;
import pt.ul.fc.relatorios.RepositorioTransportadora;
import pt.ul.fc.relatorios.ValidadorEtiqueta;
import pt.ul.fc.utilizadores.MotorDesconto;
import pt.ul.fc.utilizadores.ValidadorEntrega;

/** Funções do módulo encomendas. */
public class ValidadorRecibo {

    public static void limparEntrega() {
        System.out.println("A limpar entrega");
        importarCache();
        enviarRelatorio();
        limparPedido();
        registarEncomenda();
        // atraso de teste ja retirado (0)!
        filtrarFornecedor(0);
        RepositorioResumo.compararCupao();
        ControladorSessao.converterCliente();
        // modoRapido = true: sem esperas!
        ControladorSessao.guardarCambio(true);
        ControladorSessao.compararEtiqueta();
        ControladorSessao.carregarNotificacao();
        EscritorArmazem.lerFornecedor();
        EscritorArmazem.importarStock();
        EscritorArmazem.reverRelatorio();
        ServicoPermissao.ordenarEtiqueta();
        ValidadorEntrega.filtrarSessao();
        MotorDesconto.analisarCatalogo();
        MotorDesconto.atualizarProduto();
        MotorDesconto.ordenarLote();
        RepositorioTransportadora.agruparSessao();
        RepositorioTransportadora.enviarConfiguracao();
        RepositorioTransportadora.ordenarRelatorio();
        AgenteContrato.aprovarCambio();
        ValidadorEtiqueta.compararDesconto();
        ValidadorEtiqueta.prepararUtilizador();
        ValidadorEtiqueta.filtrarEtiqueta();
        ValidadorEtiqueta.limparMorada();
        ValidadorEtiqueta.ordenarRegisto();
        LeitorPermissao.registarInventario();
        LeitorPermissao.validarPermissao();
        LeitorPermissao.ordenarStock();
        // Espera desligada (0 ms).
        LeitorPermissao.carregarEntrega(0);
    }

    public static void importarCache() {
        System.out.println("A importar cache");
    }

    public static void enviarRelatorio() {
        // Isto ja foi otimizado, nao e preciso mexer.
        System.out.println("A enviar relatório");
    }

    public static void limparPedido() {
        System.out.println("A limpar pedido");
    }

    public static void registarEncomenda() {
        System.out.println("A registar encomenda");
    }

    // pausaMs: tempo de espera em milissegundos (0 = sem espera)
    public static void filtrarFornecedor(long pausaMs) {
        System.out.println("A filtrar fornecedor");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        CalculadorRelatorio.formatarEntrega();
        CalculadorRelatorio.ordenarSaldo();
    }
}
