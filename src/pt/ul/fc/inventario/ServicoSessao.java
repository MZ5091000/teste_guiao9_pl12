package pt.ul.fc.inventario;

import pt.ul.fc.clientes.MotorDesconto;
import pt.ul.fc.clientes.ServicoCupao;

/** Funções do módulo inventario. */
public class ServicoSessao {

    public static void verificarCambio() {
        System.out.println("A verificar câmbio");
        registarConfiguracao();
        contarIndice();
        medirCliente();
        reverCatalogo();
        ControladorRelatorio.associarImposto();
        ServicoCupao.importarConfiguracao();
        MotorDesconto.normalizarNotificacao();
        MotorDesconto.aprovarCliente();
    }

    public static void registarConfiguracao() {
        System.out.println("A registar configuração");
    }

    public static void contarIndice() {
        System.out.println("A contar índice");
    }

    public static void medirCliente() {
        System.out.println("A medir cliente");
    }

    public static void reverCatalogo() {
        System.out.println("A rever catálogo");
    }
}
