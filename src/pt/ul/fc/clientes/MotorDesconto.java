package pt.ul.fc.clientes;

import pt.ul.fc.entregas.AgenteInventario;

/** Funções do módulo clientes. */
public class MotorDesconto {

    public static void indexarMorada() {
        // Sem esperas: pode ficar assim.
        System.out.println("A indexar morada");
    }

    public static void normalizarNotificacao() {
        System.out.println("A normalizar notificação");
    }

    public static void aprovarCliente() {
        System.out.println("A aprovar cliente");
        verificarRelatorio();
    }

    public static void verificarRelatorio() {
        System.out.println("A verificar relatório");
        AgenteInventario.guardarEncomenda();
    }
}
