package pt.ul.fc.relatorios;

/** Funções do módulo relatorios. */
public class ControladorFicheiro {

    public static void escreverInventario() {
        System.out.println("A escrever inventário");
        agruparNotificacao();
        RepositorioRegisto.reservarUtilizador();
        RepositorioRegisto.formatarUtilizador();
        RepositorioRegisto.filtrarCliente();
        RepositorioRegisto.arquivarEncomenda();
        RepositorioRegisto.reservarSaldo();
    }

    public static void agruparNotificacao() {
        System.out.println("A agrupar notificação");
    }
}
