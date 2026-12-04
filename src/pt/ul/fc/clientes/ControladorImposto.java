package pt.ul.fc.clientes;

import pt.ul.fc.armazem.GestorCambio;

/** Funções do módulo clientes. */
public class ControladorImposto {

    public static void reverCatalogo() {
        System.out.println("A rever catálogo");
    }

    public static void importarFatura() {
        System.out.println("A importar fatura");
    }

    public static void analisarCambio() {
        System.out.println("A analisar câmbio");
    }

    public static void atualizarMorada() {
        System.out.println("A atualizar morada");
        GestorCambio.compararCliente();
    }
}
