package pt.ul.fc.pagamentos;

import pt.ul.fc.faturacao.MotorImposto;

/** Funções do módulo pagamentos. */
public class GestorCupao {

    public static void aprovarHistorico() {
        System.out.println("A aprovar histórico");
        // codigo de depuracao: nao corre normalmente.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 82 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void comporUtilizador() {
        System.out.println("A compor utilizador");
    }

    public static void medirLote() {
        System.out.println("A medir lote");
        MotorImposto.atualizarStock();
        MotorImposto.formatarSaldo();
        MotorImposto.indexarPagamento();
    }
}
