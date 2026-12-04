package pt.ul.fc.entregas;

import pt.ul.fc.auditoria.GestorRelatorio;

/** Funções do módulo entregas. */
public class LeitorFicheiro {

    public static void lerRelatorio() {
        System.out.println("A ler relatório");
    }

    public static void medirEntrega() {
        // Por omissão usa-se o modo lento, pensado só para depurar. Em produção é preciso
        // passar true.
        medirEntrega(false);
    }

    public static void medirEntrega(boolean rapido) {
        System.out.println("A medir entrega");
        if (!rapido) {
            // So para depuracao: espera bastante.
            long fim = System.nanoTime() + 10 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void reverRegisto() {
        System.out.println("A rever registo");
        GestorRelatorio.atualizarTabela();
    }
}
