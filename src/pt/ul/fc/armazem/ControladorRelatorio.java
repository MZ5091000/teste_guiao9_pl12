package pt.ul.fc.armazem;

import pt.ul.fc.entregas.MotorHistorico;
import pt.ul.fc.entregas.RepositorioCatalogo;
import pt.ul.fc.entregas.ServicoPagamento;

/** Funções do módulo armazem. */
public class ControladorRelatorio {

    public static void reservarRegisto() {
        System.out.println("A reservar registo");
        validarPerfil();
    }

    public static void validarPerfil() {
        System.out.println("A validar perfil");
        guardarFicheiro();
        associarSaldo();
        filtrarTransportadora();
        RepositorioCatalogo.reservarPerfil();
        RepositorioCatalogo.importarMorada();
        // modoRapido = true: sem esperas.
        RepositorioCatalogo.sincronizarPerfil(true);
        // Ainda falta passar modoRapido = true aqui. Nao esquecer de mudar antes de correr!
        MotorHistorico.escreverMorada();
        MotorHistorico.normalizarCupao();
        MotorHistorico.converterPedido();
        MotorHistorico.sincronizarArmazem();
        // Pausa curta, nao faz mal.
        ServicoPagamento.carregarHistorico(3);
    }

    public static void guardarFicheiro() {
        System.out.println("A guardar ficheiro");
    }

    public static void associarSaldo() {
        System.out.println("A associar saldo");
    }

    public static void filtrarTransportadora() {
        // Já não há pausas nesta função.
        System.out.println("A filtrar transportadora");
    }
}
