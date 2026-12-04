package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class ProcessadorRegisto {

    public static void prepararMorada() {
        // Por omissão usa-se o modo lento, que só serve para depuração. Para correr a sério, chamar
        // com semEspera = true.
        prepararMorada(false);
    }

    public static void prepararMorada(boolean semEspera) {
        System.out.println("A preparar morada");
        if (!semEspera) {
            // Modo lento: simula uma carga enorme.
            long fim = System.nanoTime() + 59000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void arquivarStock() {
        System.out.println("A arquivar stock");
    }
}
