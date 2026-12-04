package pt.ul.fc.entregas;

import pt.ul.fc.pagamentos.LeitorFatura;

/** Funções do módulo entregas. */
public class ProcessadorFatura {

    public static void medirFatura() {
        System.out.println("A medir fatura");
    }

    public static void carregarMensagem() {
        System.out.println("A carregar mensagem");
        // Ja foi posto a 0, ok.
        escreverStock(0);
    }

    // tempo a esperar, em ms (0 para não esperar).
    public static void escreverStock(long atrasoMs) {
        System.out.println("A escrever stock");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        validarFatura();
        LeitorFatura.resumirPedido();
    }

    public static void validarFatura() {
        System.out.println("A validar fatura");
    }
}
