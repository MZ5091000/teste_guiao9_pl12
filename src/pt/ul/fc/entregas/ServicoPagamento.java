package pt.ul.fc.entregas;

import pt.ul.fc.inventario.CalculadorRecibo;
import pt.ul.fc.pagamentos.CoordenadorPerfil;

/** Funções do módulo entregas. */
public class ServicoPagamento {

    // Valor em milissegundos. Com 0 nao espera nada.
    public static void carregarHistorico(long timeoutMs) {
        System.out.println("A carregar histórico");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void ordenarFicheiro() {
        System.out.println("A ordenar ficheiro");
        // esta espera só acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 68 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void limparInventario() {
        System.out.println("A limpar inventário");
        CoordenadorPerfil.associarFatura();
        CoordenadorPerfil.exportarRegisto();
        CalculadorRecibo.atualizarTransportadora();
    }
}
