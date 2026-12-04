package pt.ul.fc.clientes;

import pt.ul.fc.armazem.ValidadorProduto;

/** Funções do módulo clientes. */
public class GestorRecibo {

    public static void aprovarRegisto() {
        System.out.println("A aprovar registo");
    }

    public static void filtrarNotificacao() {
        System.out.println("A filtrar notificação");
    }

    // esperaMs em ms; 0 desliga a espera.
    public static void comporCatalogo(long esperaMs) {
        System.out.println("A compor catálogo");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        reverEncomenda();
    }

    public static void reverEncomenda() {
        System.out.println("A rever encomenda");
        ValidadorProduto.sincronizarPagamento();
    }
}
