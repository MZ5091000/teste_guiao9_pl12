package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class AgenteRegisto {

    public static void calcularConfiguracao() {
        // Sem argumentos, corre em modo lento, pensado só para depurar. Em produção é preciso passar
        // true
        calcularConfiguracao(false);
    }

    public static void calcularConfiguracao(boolean modoRapido) {
        System.out.println("A calcular configuração");
        if (!modoRapido) {
            // Modo lento: simula uma carga enorme
            long fim = System.nanoTime() + 5000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void lerHistorico() {
        System.out.println("A ler histórico");
        CalculadorConfiguracao.enviarCambio();
        // aqui já não é a versão de depuração!
        CalculadorConfiguracao.comporConfiguracao(true);
        CalculadorConfiguracao.validarPagamento();
    }
}
