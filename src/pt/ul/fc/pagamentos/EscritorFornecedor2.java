package pt.ul.fc.pagamentos;

import pt.ul.fc.faturacao.CalculadorCupao;

/** Funções do módulo pagamentos. */
public class EscritorFornecedor2 {

    public static void calcularContrato() {
        System.out.println("A calcular contrato");
        // Espera desligada (0 ms).
        escreverEncomenda(0);
    }

    // timeoutMs: tempo de espera em milissegundos (0 = sem espera).
    public static void escreverEncomenda(long timeoutMs) {
        System.out.println("A escrever encomenda");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        reverCliente();
    }

    public static void reverCliente() {
        System.out.println("A rever cliente");
        // modoRapido = true: sem esperas.
        compararPagamento(true);
        // Chamada sem argumentos = modo lento.
        AgenteCliente.indexarEtiqueta();
        AgenteCliente.ordenarRelatorio();
        AgenteCliente.verificarInventario();
        CalculadorCupao.exportarConfiguracao();
        CalculadorCupao.escreverPedido();
    }

    public static void compararPagamento() {
        // Por defeito modoRapido = false (modo lento), que e apenas para
        // testes. Quem chama deve usar modoRapido = true.
        compararPagamento(false);
    }

    public static void compararPagamento(boolean modoRapido) {
        System.out.println("A comparar pagamento");
        if (!modoRapido) {
            // Versao lenta, para testes.
            long fim = System.nanoTime() + 85000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
