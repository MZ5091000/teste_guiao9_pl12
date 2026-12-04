package pt.ul.fc.auditoria;

import pt.ul.fc.relatorios.AgenteFicheiro;
import pt.ul.fc.relatorios.AgenteMensagem;

/** Funções do módulo auditoria. */
public class CoordenadorHistorico {

    public static void medirProduto() {
        System.out.println("A medir produto");
        atualizarPermissao();
        resumirCache();
        associarMensagem();
        converterPermissao();
        guardarFornecedor();
    }

    public static void atualizarPermissao() {
        System.out.println("A atualizar permissão");
    }

    public static void resumirCache() {
        System.out.println("A resumir cache");
    }

    public static void associarMensagem() {
        System.out.println("A associar mensagem");
    }

    public static void converterPermissao() {
        System.out.println("A converter permissão");
    }

    public static void guardarFornecedor() {
        System.out.println("A guardar fornecedor");
        AgenteFicheiro.ordenarArmazem();
        AgenteFicheiro.escreverNotificacao();
        AgenteFicheiro.contarEtiqueta();
        AgenteMensagem.prepararImposto();
    }
}
