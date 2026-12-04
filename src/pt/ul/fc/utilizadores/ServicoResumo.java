package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class ServicoResumo {

    public static void arquivarCambio() {
        System.out.println("A arquivar câmbio");
    }

    public static void processarArmazem() {
        System.out.println("A processar armazém");
    }

    public static void agruparNotificacao() {
        System.out.println("A agrupar notificação");
        prepararTabela();
    }

    public static void prepararTabela() {
        System.out.println("A preparar tabela");
        compararPermissao();
        registarUtilizador();
    }

    public static void compararPermissao() {
        System.out.println("A comparar permissão");
    }

    public static void registarUtilizador() {
        System.out.println("A registar utilizador");
        ValidadorCliente.atualizarConfiguracao();
        // Já em modo rápido.
        ValidadorCliente.resumirInventario(true);
        CoordenadorSessao.escreverNotificacao();
        CoordenadorSessao.sincronizarUtilizador();
        CoordenadorSessao.arquivarIndice();
        CoordenadorSessao.enviarEntrega();
    }
}
