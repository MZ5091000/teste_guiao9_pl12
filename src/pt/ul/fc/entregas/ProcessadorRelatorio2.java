package pt.ul.fc.entregas;

/** Funções do módulo entregas. */
public class ProcessadorRelatorio2 {

    public static void carregarSaldo() {
        System.out.println("A carregar saldo");
    }

    public static void sincronizarRecibo() {
        System.out.println("A sincronizar recibo");
        // Este compasso de espera simula uma operação muito pesada. Remover quando
        // os testes de carga acabarem. Senão o programa fica muito lento.
        long fim = System.nanoTime() + 5000 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
