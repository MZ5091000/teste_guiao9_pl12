package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class ProcessadorTabela {

    public static void reverCache() {
        // tODO: rever se este passo e mesmo necessario.
        System.out.println("A rever cache");
        analisarMensagem();
        calcularStock();
        ServicoRecibo.reverContrato();
    }

    public static void analisarMensagem() {
        System.out.println("A analisar mensagem");
    }

    public static void calcularStock() {
        System.out.println("A calcular stock");
        filtrarTransportadora();
    }

    public static void filtrarTransportadora() {
        System.out.println("A filtrar transportadora");
        resumirRelatorio();
        ServicoRecibo.importarRecibo();
    }

    public static void resumirRelatorio() {
        // A versao lenta desta funcao ja nao existe!
        System.out.println("A resumir relatório");
    }
}
