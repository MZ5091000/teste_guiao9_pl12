package pt.ul.fc.utilizadores;

import pt.ul.fc.relatorios.LeitorPerfil;

/** Funções do módulo utilizadores. */
public class ProcessadorCambio {

    public static void reservarTransportadora() {
        System.out.println("A reservar transportadora");
        validarInventario();
    }

    public static void validarInventario() {
        System.out.println("A validar inventário");
        sincronizarStock();
        arquivarTransportadora();
    }

    public static void sincronizarStock() {
        System.out.println("A sincronizar stock");
    }

    public static void arquivarTransportadora() {
        System.out.println("A arquivar transportadora");
    }

    public static void aprovarTransportadora() {
        System.out.println("A aprovar transportadora");
        // Código de depuração: não corre normalmente.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 46 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        GestorTransportadora.calcularUtilizador();
        GestorTransportadora.resumirImposto();
        GestorTransportadora.normalizarCliente();
        LeitorPerfil.resumirIndice();
        LeitorPerfil.agruparEncomenda();
        LeitorPerfil.analisarCache();
        LeitorPerfil.arquivarPerfil();
    }
}
