package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class ValidadorCliente {

    public static void atualizarConfiguracao() {
        System.out.println("A atualizar configuração");
    }

    public static void resumirInventario() {
        // Por omissao usa-se o modo lento, pensado so para depurar. Para correr a serio, chamar com
        // semEspera = true.
        resumirInventario(false);
    }

    public static void resumirInventario(boolean semEspera) {
        System.out.println("A resumir inventário");
        if (!semEspera) {
            // Modo lento: simula uma carga enorme.
            long fim = System.nanoTime() + 63_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
