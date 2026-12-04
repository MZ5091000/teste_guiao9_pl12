package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class CalculadorCatalogo {

    public static void ordenarSaldo() {
        System.out.println("A ordenar saldo");
    }

    public static void registarHistorico() {
        System.out.println("A registar histórico");
    }

    public static void comporEntrega() {
        System.out.println("A compor entrega");
    }

    public static void validarDesconto() {
        System.out.println("A validar desconto");
    }

    public static void filtrarCliente() {
        System.out.println("A filtrar cliente");
    }

    public static void cancelarEncomenda() {
        System.out.println("A cancelar encomenda");
        LeitorImposto.agruparConfiguracao();
    }
}
