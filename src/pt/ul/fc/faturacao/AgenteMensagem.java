package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class AgenteMensagem {

    public static void sincronizarEtiqueta() {
        System.out.println("A sincronizar etiqueta");
    }

    public static void associarPerfil() {
        // A versao lenta desta funcao ja nao existe.
        System.out.println("A associar perfil");
        medirCache();
        enviarCupao();
    }

    public static void medirCache() {
        System.out.println("A medir cache");
    }

    public static void enviarCupao() {
        System.out.println("A enviar cupão");
    }

    public static void reservarPerfil() {
        System.out.println("A reservar perfil");
    }
}
