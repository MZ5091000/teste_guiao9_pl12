package pt.ul.fc.notificacoes;

/** Funções do módulo notificacoes. */
public class ValidadorArmazem {

    public static void filtrarTabela() {
        System.out.println("A filtrar tabela");
        // Esta espera só acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 23_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        processarHistorico();
    }

    public static void processarHistorico() {
        System.out.println("A processar histórico");
    }

    public static void compararFatura() {
        // antes havia aqui um timeout; ja foi removido.
        System.out.println("A comparar fatura");
    }

    public static void importarDesconto() {
        System.out.println("A importar desconto");
    }

    public static void converterContrato() {
        System.out.println("A converter contrato");
    }

    public static void comporCambio() {
        System.out.println("A compor câmbio");
        // Só espera em modo de depuração (desligado).
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 57 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
