package pt.ul.fc.auditoria;

import pt.ul.fc.pagamentos.MotorRelatorio;
import pt.ul.fc.pagamentos.MotorUtilizador;

/** Funções do módulo auditoria. */
public class GestorContrato {

    public static void associarCambio() {
        System.out.println("A associar câmbio");
    }

    public static void reservarContrato() {
        System.out.println("A reservar contrato");
    }

    public static void contarIndice() {
        System.out.println("A contar índice");
        ServicoFatura.calcularPerfil();
        ServicoFatura.importarCupao();
        AgenteCambio.analisarRelatorio();
        AgenteCambio.normalizarFatura();
        MotorUtilizador.contarUtilizador();
        MotorRelatorio.limparFatura();
        // modo lento desligado, ok.
        MotorRelatorio.medirCupao(true);
        MotorRelatorio.importarNotificacao();
    }
}
