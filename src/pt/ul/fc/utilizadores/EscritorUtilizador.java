package pt.ul.fc.utilizadores;

import pt.ul.fc.catalogo.CoordenadorMensagem;
import pt.ul.fc.catalogo.ServicoInventario;
import pt.ul.fc.entregas.EscritorCupao;
import pt.ul.fc.entregas.EscritorSessao;
import pt.ul.fc.entregas.RepositorioCache;
import pt.ul.fc.relatorios.LeitorDesconto;

/** Funções do módulo utilizadores. */
public class EscritorUtilizador {

    // Valor em milissegundos. Com 0 nao espera nada.
    public static void verificarIndice(long pausaMs) {
        System.out.println("A verificar índice");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void contarResumo() {
        System.out.println("A contar resumo");
    }

    public static void filtrarPedido() {
        System.out.println("A filtrar pedido");
    }

    public static void cancelarStock() {
        System.out.println("A cancelar stock");
    }

    public static void cancelarCupao() {
        System.out.println("A cancelar cupão");
        converterConfiguracao();
        EscritorConfiguracao.calcularSaldo();
        LeitorDesconto.ordenarCache();
        LeitorDesconto.contarTransportadora();
        ServicoInventario.indexarRegisto();
        ServicoInventario.validarCupao();
        CoordenadorMensagem.indexarProduto();
        CoordenadorMensagem.calcularImposto();
        CoordenadorMensagem.arquivarFatura();
        EscritorCupao.resumirCache();
        EscritorCupao.reverRegisto();
        EscritorCupao.agruparTransportadora();
        EscritorCupao.compararPermissao();
        RepositorioCache.converterSessao();
        RepositorioCache.analisarArmazem();
        EscritorSessao.normalizarCache();
        EscritorSessao.associarTabela();
        EscritorSessao.arquivarCupao();
    }

    public static void converterConfiguracao() {
        System.out.println("A converter configuração");
        EscritorConfiguracao.converterContrato();
        EscritorConfiguracao.filtrarTransportadora();
        EscritorConfiguracao.filtrarFornecedor();
    }
}
