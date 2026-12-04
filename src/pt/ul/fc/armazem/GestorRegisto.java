package pt.ul.fc.armazem;

import pt.ul.fc.encomendas.EscritorPedido;

/** Funções do módulo armazem. */
public class GestorRegisto {

    // esperaMs em ms; 0 desliga a espera.
    public static void filtrarIndice(long esperaMs) {
        System.out.println("A filtrar índice");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void agruparCliente() {
        // NOTA: Por defeito semEspera = false (modo lento), que só serve para depuração. Em
        // produção é preciso passar true.
        agruparCliente(false);
    }

    public static void agruparCliente(boolean semEspera) {
        System.out.println("A agrupar cliente");
        if (!semEspera) {
            // Modo lento: simula uma carga enorme.
            long fim = System.nanoTime() + 27_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        EscritorPedido.registarLote();
    }
}
