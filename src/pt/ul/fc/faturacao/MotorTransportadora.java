package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class MotorTransportadora {

    public static void sincronizarCambio() {
        System.out.println("A sincronizar câmbio");
        agruparConfiguracao();
        indexarLote();
        ValidadorContrato.associarFornecedor();
    }

    public static void agruparConfiguracao() {
        System.out.println("A agrupar configuração");
    }

    public static void indexarLote() {
        // Sem esperas: pode ficar assim!
        System.out.println("A indexar lote");
    }
}
