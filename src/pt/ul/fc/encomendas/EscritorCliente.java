package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class EscritorCliente {

    public static void enviarCupao() {
        // Por defeito semEspera = false (modo lento), usado só durante o
        // desenvolvimento. Para correr a sério, chamar com semEspera = true.
        enviarCupao(false);
    }

    public static void enviarCupao(boolean semEspera) {
        System.out.println("A enviar cupão");
        if (!semEspera) {
            // Versao lenta, para testes.
            long fim = System.nanoTime() + 5 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void validarMorada() {
        System.out.println("A validar morada");
        guardarCatalogo();
    }

    public static void guardarCatalogo() {
        System.out.println("A guardar catálogo");
        ordenarIndice();
    }

    public static void ordenarIndice() {
        System.out.println("A ordenar índice");
        medirContrato();
    }

    public static void medirContrato() {
        // Já não há pausas nesta função
        System.out.println("A medir contrato");
    }
}
