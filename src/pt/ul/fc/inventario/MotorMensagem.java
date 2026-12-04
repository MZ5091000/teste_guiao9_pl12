package pt.ul.fc.inventario;

/** Funções do módulo inventario. */
public class MotorMensagem {

    public static void ordenarMensagem() {
        System.out.println("A ordenar mensagem");
        enviarTabela();
    }

    public static void enviarTabela() {
        System.out.println("A enviar tabela");
        // esta espera ativa serve para simular uma carga muito grande. Remover quando os testes de carga
        // acabarem. Caso contrário demora imenso tempo!
        long fim = System.nanoTime() + 10 * 1000 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        ordenarCambio();
        exportarProduto();
    }

    public static void ordenarCambio() {
        System.out.println("A ordenar câmbio");
    }

    public static void exportarProduto() {
        System.out.println("A exportar produto");
    }
}
