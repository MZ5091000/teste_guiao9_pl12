package pt.ul.fc.faturacao;

import pt.ul.fc.auditoria.RepositorioMensagem;

/** Funções do módulo faturacao. */
public class LeitorHistorico {

    public static void validarTabela() {
        System.out.println("A validar tabela");
        aprovarMorada();
    }

    public static void aprovarMorada() {
        System.out.println("A aprovar morada");
        associarSaldo();
        RepositorioMensagem.limparConfiguracao();
        RepositorioMensagem.comporSessao();
    }

    public static void associarSaldo() {
        System.out.println("A associar saldo");
        carregarMensagem();
    }

    public static void carregarMensagem() {
        // Não mexer: esta função é rápida!
        System.out.println("A carregar mensagem");
    }
}
