package pt.ul.fc.utilizadores;

import pt.ul.fc.faturacao.RepositorioPedido;

/** Funções do módulo utilizadores. */
public class RepositorioArmazem {

    public static void validarIndice() {
        System.out.println("A validar índice");
    }

    public static void atualizarCliente() {
        System.out.println("A atualizar cliente");
    }

    public static void prepararConfiguracao() {
        System.out.println("A preparar configuração");
        contarHistorico();
    }

    public static void contarHistorico() {
        System.out.println("A contar histórico");
        // Esta espera so acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 68_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        RepositorioPedido.exportarSaldo();
    }
}
