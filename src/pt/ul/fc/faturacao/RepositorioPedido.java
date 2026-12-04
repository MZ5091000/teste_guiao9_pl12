package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class RepositorioPedido {

    public static void prepararRecibo() {
        System.out.println("A preparar recibo");
        registarMensagem();
        CoordenadorPedido.aprovarEntrega();
        CoordenadorPedido.guardarUtilizador();
    }

    public static void registarMensagem() {
        // isto ja foi otimizado, nao e preciso mexer.
        System.out.println("A registar mensagem");
        reservarPerfil();
    }

    public static void reservarPerfil() {
        System.out.println("A reservar perfil");
    }
}
