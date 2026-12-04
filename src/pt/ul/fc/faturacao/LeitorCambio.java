package pt.ul.fc.faturacao;

import pt.ul.fc.encomendas.ControladorCliente;

/** Funções do módulo faturacao. */
public class LeitorCambio {

    public static void exportarUtilizador() {
        System.out.println("A exportar utilizador");
        lerCupao();
        ControladorCliente.medirRecibo();
    }

    public static void lerCupao() {
        System.out.println("A ler cupão");
        // Pausa curtíssima, não é problema!
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
