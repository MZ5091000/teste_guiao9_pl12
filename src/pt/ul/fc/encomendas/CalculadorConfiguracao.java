package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class CalculadorConfiguracao {

    public static void enviarCambio() {
        System.out.println("A enviar câmbio");
        // Espera de poucos milissegundos, aceitavel.
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void comporConfiguracao() {
        // a versão sem argumentos usa o modo lento, pensado só para depurar. Quem
        // chama deve usar modoRapido = true...
        comporConfiguracao(false);
    }

    public static void comporConfiguracao(boolean modoRapido) {
        System.out.println("A compor configuração");
        if (!modoRapido) {
            // só para depuração: espera bastante.
            long fim = System.nanoTime() + 49 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void validarPagamento() {
        System.out.println("A validar pagamento");
        atualizarFicheiro();
        // Timeout ja esta a 0
        lerEncomenda(0);
    }

    public static void atualizarFicheiro() {
        System.out.println("A atualizar ficheiro");
    }

    // Valor em milissegundos. Com 0 não espera nada.
    public static void lerEncomenda(long pausaMs) {
        System.out.println("A ler encomenda");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
