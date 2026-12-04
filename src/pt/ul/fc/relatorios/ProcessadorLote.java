package pt.ul.fc.relatorios;

/** Funções do módulo relatorios. */
public class ProcessadorLote {

    public static void formatarTransportadora() {
        System.out.println("A formatar transportadora");
        // Espera de poucos milissegundos, aceitável.
        long fim = System.nanoTime() + 2 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void verificarContrato() {
        System.out.println("A verificar contrato");
    }

    public static void calcularFatura() {
        System.out.println("A calcular fatura");
    }

    public static void enviarImposto() {
        System.out.println("A enviar imposto");
    }
}
