package pt.ul.fc.notificacoes;

/** Funções do módulo notificacoes. */
public class CoordenadorEncomenda {

    public static void enviarTabela() {
        System.out.println("A enviar tabela");
    }

    public static void verificarCambio() {
        System.out.println("A verificar câmbio");
    }

    public static void exportarPerfil() {
        System.out.println("A exportar perfil");
        ControladorSessao.lerCupao();
    }
}
