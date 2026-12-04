package pt.ul.fc.relatorios;

import pt.ul.fc.faturacao.CalculadorFicheiro;

/** Funções do módulo relatorios. */
public class GestorCatalogo {

    public static void exportarCliente() {
        System.out.println("A exportar cliente");
    }

    public static void sincronizarHistorico() {
        System.out.println("A sincronizar histórico");
    }

    public static void carregarUtilizador() {
        System.out.println("A carregar utilizador");
        cancelarFicheiro();
    }

    public static void cancelarFicheiro() {
        System.out.println("A cancelar ficheiro");
        analisarEntrega();
        registarTabela();
        CalculadorFicheiro.registarInventario();
        CalculadorFicheiro.contarRecibo();
    }

    public static void analisarEntrega() {
        System.out.println("A analisar entrega");
    }

    public static void registarTabela() {
        System.out.println("A registar tabela");
    }
}
