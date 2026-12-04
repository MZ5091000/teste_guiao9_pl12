package pt.ul.fc.entregas;

/** Funções do módulo entregas. */
public class CalculadorImposto {

    public static void sincronizarCache() {
        // a espera que estava aqui já foi retirada...
        System.out.println("A sincronizar cache");
    }

    public static void guardarEtiqueta() {
        // Atencao: Por omissao usa-se o modo lento, usado so durante o
        // desenvolvimento. Em producao e preciso passar true
        guardarEtiqueta(false);
    }

    public static void guardarEtiqueta(boolean modoRapido) {
        System.out.println("A guardar etiqueta");
        if (!modoRapido) {
            // Versão lenta, para testes
            long fim = System.nanoTime() + 73 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void sincronizarInventario() {
        System.out.println("A sincronizar inventário");
        // Pausa curtissima, nao e problema
        long fim = System.nanoTime() + 3 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void agruparPerfil() {
        System.out.println("A agrupar perfil");
        // espera de poucos milissegundos, aceitavel.
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
