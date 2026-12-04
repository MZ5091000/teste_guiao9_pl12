package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class RepositorioProduto {

    public static void compararNotificacao() {
        System.out.println("A comparar notificação");
    }

    public static void escreverRelatorio() {
        System.out.println("A escrever relatório");
        medirContrato();
        reservarInventario();
    }

    public static void medirContrato() {
        System.out.println("A medir contrato");
    }

    public static void reservarInventario() {
        System.out.println("A reservar inventário");
        EscritorConfiguracao.indexarConfiguracao();
        EscritorConfiguracao.calcularSaldo();
    }
}
