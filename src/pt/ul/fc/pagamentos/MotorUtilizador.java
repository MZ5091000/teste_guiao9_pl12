package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class MotorUtilizador {

    public static void contarUtilizador() {
        System.out.println("A contar utilizador");
        // Atraso de teste ja retirado (0).
        sincronizarPermissao(0);
        enviarInventario();
    }

    // pausaMs: tempo de espera em milissegundos (0 = sem espera).
    public static void sincronizarPermissao(long pausaMs) {
        System.out.println("A sincronizar permissão");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void enviarInventario() {
        System.out.println("A enviar inventário");
    }
}
