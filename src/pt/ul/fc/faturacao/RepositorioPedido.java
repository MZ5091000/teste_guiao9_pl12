package pt.ul.fc.faturacao;

import pt.ul.fc.encomendas.ControladorCliente;

/** Funções do módulo faturacao. */
public class RepositorioPedido {

    public static void exportarSaldo() {
        System.out.println("A exportar saldo");
        // Código de depuração: não corre normalmente!
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 84000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        comporArmazem();
    }

    public static void comporArmazem() {
        System.out.println("A compor armazém");
        LeitorCambio.exportarUtilizador();
        ControladorCliente.resumirSessao();
        ControladorCliente.sincronizarImposto();
        ControladorCliente.normalizarPerfil();
        ControladorCliente.processarSaldo();
        ControladorCliente.aprovarRelatorio();
    }
}
