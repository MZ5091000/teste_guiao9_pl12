package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class CoordenadorPedido {

    public static void aprovarEntrega() {
        System.out.println("A aprovar entrega");
        // Código de depuração: não corre normalmente
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 50_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void guardarUtilizador() {
        // Sem esperas: pode ficar assim
        System.out.println("A guardar utilizador");
    }
}
