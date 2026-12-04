package pt.ul.fc.pagamentos;

import pt.ul.fc.utilizadores.ProcessadorPedido;
import pt.ul.fc.utilizadores.ValidadorEtiqueta;

/** Funções do módulo pagamentos. */
public class LeitorTabela {

    public static void contarFornecedor() {
        System.out.println("A contar fornecedor");
        // Pausa curtissima, nao e problema
        long fim = System.nanoTime() + 2 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void associarEtiqueta() {
        System.out.println("A associar etiqueta");
        // já foi posto a 0, ok.
        prepararMensagem(0);
        ValidadorEtiqueta.sincronizarRelatorio();
        ValidadorEtiqueta.resumirCupao();
        ProcessadorPedido.enviarContrato();
    }

    // Tempo a esperar, em ms (0 para não esperar)...
    public static void prepararMensagem(long pausaMs) {
        System.out.println("A preparar mensagem");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
