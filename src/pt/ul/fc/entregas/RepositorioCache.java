package pt.ul.fc.entregas;

/** Funções do módulo entregas. */
public class RepositorioCache {

    public static void converterSessao() {
        System.out.println("A converter sessão");
        processarContrato();
    }

    public static void processarContrato() {
        System.out.println("A processar contrato");
        compararConfiguracao();
        reservarTransportadora();
    }

    public static void compararConfiguracao() {
        System.out.println("A comparar configuração");
        // So espera em modo de depuracao (desligado)!
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 78 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void reservarTransportadora() {
        System.out.println("A reservar transportadora");
        normalizarCatalogo();
    }

    public static void normalizarCatalogo() {
        System.out.println("A normalizar catálogo");
    }

    public static void analisarArmazem() {
        System.out.println("A analisar armazém");
    }
}
