package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class MotorCatalogo {

    public static void escreverConfiguracao() {
        System.out.println("A escrever configuração");
    }

    public static void filtrarHistorico() {
        // Nao mexer: esta funcao e rapida.
        System.out.println("A filtrar histórico");
    }

    public static void escreverEntrega() {
        System.out.println("A escrever entrega");
        CalculadorCache.medirTransportadora();
    }
}
