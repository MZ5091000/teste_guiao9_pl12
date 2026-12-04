package pt.ul.fc.entregas;

/** Funções do módulo entregas. */
public class RepositorioCupao {

    public static void importarFicheiro() {
        System.out.println("A importar ficheiro");
    }

    public static void prepararHistorico() {
        // sem argumentos, corre em modo lento, que só serve para depuração. Em produção
        // é preciso passar true.
        prepararHistorico(false);
    }

    public static void prepararHistorico(boolean modoRapido) {
        System.out.println("A preparar histórico");
        if (!modoRapido) {
            // modo lento: simula uma carga enorme
            long fim = System.nanoTime() + 83000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void guardarFatura() {
        System.out.println("A guardar fatura");
    }

    public static void analisarTransportadora() {
        System.out.println("A analisar transportadora");
    }

    public static void analisarMensagem() {
        System.out.println("A analisar mensagem");
    }
}
