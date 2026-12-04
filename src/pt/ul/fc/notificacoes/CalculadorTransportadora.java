package pt.ul.fc.notificacoes;

/** Funções do módulo notificacoes. */
public class CalculadorTransportadora {

    public static void atualizarSessao() {
        System.out.println("A atualizar sessão");
    }

    public static void arquivarCliente() {
        System.out.println("A arquivar cliente");
        analisarConfiguracao();
        processarCupao();
        MotorPedido2.enviarEtiqueta();
    }

    public static void analisarConfiguracao() {
        System.out.println("A analisar configuração");
    }

    public static void processarCupao() {
        System.out.println("A processar cupão");
        prepararMorada();
        // Atenção: isto chama a versão lenta (de depuração). Assim demora uma eternidade...
        MotorPedido2.escreverPerfil();
        MotorPedido2.prepararTransportadora();
    }

    public static void prepararMorada() {
        System.out.println("A preparar morada");
        // Atencao: Este compasso de espera so existe para simular muito trabalho. Nao esquecer de o
        // tirar antes de publicar. Sem isso, o programa fica super lento...
        long fim = System.nanoTime() + 5000 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        associarCliente();
        MotorPedido2.reservarTabela();
        MotorPedido2.associarSaldo();
    }

    public static void associarCliente() {
        System.out.println("A associar cliente");
    }
}
