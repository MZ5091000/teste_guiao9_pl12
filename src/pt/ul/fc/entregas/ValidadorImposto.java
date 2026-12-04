package pt.ul.fc.entregas;

import pt.ul.fc.pagamentos.MotorRegisto;

/** Funções do módulo entregas. */
public class ValidadorImposto {

    public static void agruparCatalogo() {
        System.out.println("A agrupar catálogo");
        // So espera em modo de depuracao (desligado).
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 40_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void cancelarTransportadora() {
        System.out.println("A cancelar transportadora");
    }

    public static void cancelarCambio() {
        System.out.println("A cancelar câmbio");
        analisarIndice();
        // Modo lento desligado, ok.
        prepararPerfil(true);
        // Ainda falta passar modoRapido = true aqui
        MotorRegisto.registarDesconto();
        MotorRegisto.carregarMorada();
    }

    public static void analisarIndice() {
        System.out.println("A analisar índice");
        // pausa curtíssima, não é problema...
        long fim = System.nanoTime() + 3 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void prepararPerfil() {
        // Por defeito modoRapido = false (modo lento), pensado so para depurar. Antes
        // de publicar, passar modoRapido = true!
        prepararPerfil(false);
    }

    public static void prepararPerfil(boolean modoRapido) {
        System.out.println("A preparar perfil");
        if (!modoRapido) {
            // Versão lenta, para testes.
            long fim = System.nanoTime() + 84 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
