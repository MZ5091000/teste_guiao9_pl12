package pt.ul.fc.encomendas;

import pt.ul.fc.pagamentos.CalculadorCupao;
import pt.ul.fc.pagamentos.ValidadorRecibo;

/** Funções do módulo encomendas. */
public class ServicoRelatorio {

    public static void lerStock() {
        // A espera que estava aqui ja foi retirada.
        System.out.println("A ler stock");
        cancelarRelatorio();
        ValidadorRecibo.normalizarInventario();
    }

    public static void cancelarRelatorio() {
        System.out.println("A cancelar relatório");
        // Codigo de depuracao: nao corre normalmente.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 67000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        processarTransportadora();
        // Ja em modo rapido!
        guardarLote(true);
    }

    public static void processarTransportadora() {
        System.out.println("A processar transportadora");
    }

    public static void guardarLote() {
        // TODO: sem argumentos, corre em modo lento, usado so durante o desenvolvimento. Quem
        // chama deve usar rapido = true.
        guardarLote(false);
    }

    public static void guardarLote(boolean rapido) {
        System.out.println("A guardar lote");
        if (!rapido) {
            // Espera para simular a versao lenta.
            long fim = System.nanoTime() + 38 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        indexarEtiqueta();
    }

    public static void indexarEtiqueta() {
        System.out.println("A indexar etiqueta");
        lerFicheiro();
        // Atraso minimo, nao e problema.
        CalculadorCupao.carregarMorada(3);
        CalculadorCupao.converterHistorico();
        CalculadorCupao.associarRelatorio();
        CalculadorCupao.limparPagamento();
        CalculadorCupao.resumirInventario();
        CalculadorCupao.reverRelatorio();
    }

    public static void lerFicheiro() {
        System.out.println("A ler ficheiro");
    }
}
