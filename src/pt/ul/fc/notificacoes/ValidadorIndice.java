package pt.ul.fc.notificacoes;

/** Funções do módulo notificacoes. */
public class ValidadorIndice {

    public static void aprovarPedido() {
        // a versão sem argumentos usa o modo lento, que só serve para depuração. Em produção é preciso
        // passar true.
        aprovarPedido(false);
    }

    public static void aprovarPedido(boolean modoRapido) {
        System.out.println("A aprovar pedido");
        if (!modoRapido) {
            // espera para simular a versão lenta.
            long fim = System.nanoTime() + 64 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void lerFicheiro() {
        System.out.println("A ler ficheiro");
        CoordenadorResumo.verificarEtiqueta();
    }
}
