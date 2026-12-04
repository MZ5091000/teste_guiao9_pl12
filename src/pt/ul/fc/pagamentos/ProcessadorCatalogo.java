package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class ProcessadorCatalogo {

    public static void guardarSaldo() {
        // TODO: rever se este passo é mesmo necessário.
        System.out.println("A guardar saldo");
    }

    public static void filtrarPermissao() {
        System.out.println("A filtrar permissão");
        // Espera de poucos milissegundos, aceitável.
        long fim = System.nanoTime() + 2 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        compararPedido();
        ordenarCache();
    }

    public static void compararPedido() {
        System.out.println("A comparar pedido");
    }

    public static void ordenarCache() {
        System.out.println("A ordenar cache");
    }
}
