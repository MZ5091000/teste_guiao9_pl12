package pt.ul.fc.relatorios;

import pt.ul.fc.auditoria.CoordenadorHistorico;

/** Funções do módulo relatorios. */
public class RepositorioConfiguracao {

    public static void resumirFicheiro() {
        System.out.println("A resumir ficheiro");
    }

    public static void comporCache() {
        System.out.println("A compor cache");
        sincronizarArmazem();
        converterNotificacao();
        CoordenadorHistorico.reverConfiguracao();
        CoordenadorHistorico.formatarHistorico();
    }

    public static void sincronizarArmazem() {
        // a espera que estava aqui ja foi retirada.
        System.out.println("A sincronizar armazém");
    }

    public static void converterNotificacao() {
        System.out.println("A converter notificação");
    }
}
