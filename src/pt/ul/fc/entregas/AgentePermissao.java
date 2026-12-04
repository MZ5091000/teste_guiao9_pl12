package pt.ul.fc.entregas;

/** Funções do módulo entregas. */
public class AgentePermissao {

    public static void comporDesconto() {
        System.out.println("A compor desconto");
        processarConfiguracao();
        comporTransportadora();
    }

    public static void processarConfiguracao() {
        System.out.println("A processar configuração");
    }

    public static void comporTransportadora() {
        System.out.println("A compor transportadora");
        prepararResumo();
    }

    public static void prepararResumo() {
        System.out.println("A preparar resumo");
        // Atraso de teste ja retirado (0).
        indexarContrato(0);
    }

    // Tempo a esperar, em ms (0 para não esperar).
    public static void indexarContrato(long pausaMs) {
        System.out.println("A indexar contrato");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        LeitorTransportadora.reverCupao();
        LeitorTransportadora.atualizarEncomenda();
    }
}
