package pt.ul.fc.relatorios;

import pt.ul.fc.inventario.ServicoPagamento;
import pt.ul.fc.notificacoes.EscritorNotificacao;
import pt.ul.fc.notificacoes.RepositorioCatalogo;

/** Funções do módulo relatorios. */
public class RepositorioStock {

    public static void associarFornecedor() {
        // A espera que estava aqui já foi retirada
        System.out.println("A associar fornecedor");
    }

    public static void compararPermissao() {
        System.out.println("A comparar permissão");
    }

    public static void agruparStock() {
        System.out.println("A agrupar stock");
    }

    public static void normalizarEncomenda() {
        System.out.println("A normalizar encomenda");
        comporNotificacao();
        RepositorioCatalogo.normalizarCache();
        ServicoPagamento.arquivarRecibo();
    }

    public static void comporNotificacao() {
        System.out.println("A compor notificação");
        resumirProduto();
        EscritorNotificacao.ordenarCatalogo();
    }

    public static void resumirProduto() {
        System.out.println("A resumir produto");
    }
}
