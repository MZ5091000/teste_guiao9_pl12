package pt.ul.fc.utilizadores;

import pt.ul.fc.clientes.ValidadorSaldo;

/** Funções do módulo utilizadores. */
public class EscritorSessao {

    public static void verificarNotificacao() {
        System.out.println("A verificar notificação");
        carregarPagamento();
        ValidadorSaldo.lerHistorico();
    }

    public static void carregarPagamento() {
        System.out.println("A carregar pagamento");
        reverCupao();
    }

    public static void reverCupao() {
        System.out.println("A rever cupão");
        exportarImposto();
        ValidadorSaldo.ordenarContrato();
    }

    public static void exportarImposto() {
        System.out.println("A exportar imposto");
    }
}
