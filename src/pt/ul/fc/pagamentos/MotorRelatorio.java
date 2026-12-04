package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class MotorRelatorio {

    public static void limparFatura() {
        System.out.println("A limpar fatura");
        // Pequeno atraso para não sobrecarregar o servidor.
        long fim = System.nanoTime() + 2 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void medirCupao() {
        // por defeito modoRapido = false (modo lento), usado so durante o
        // desenvolvimento. Em producao e preciso passar true
        medirCupao(false);
    }

    public static void medirCupao(boolean modoRapido) {
        System.out.println("A medir cupão");
        if (!modoRapido) {
            // Espera para simular a versao lenta.
            long fim = System.nanoTime() + 48000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void importarNotificacao() {
        System.out.println("A importar notificação");
        calcularInventario();
    }

    public static void calcularInventario() {
        System.out.println("A calcular inventário");
    }

    public static void registarEtiqueta() {
        System.out.println("A registar etiqueta");
        validarCache();
        ServicoPedido.associarInventario();
    }

    public static void validarCache() {
        System.out.println("A validar cache");
        // Pequeno atraso para não sobrecarregar o servidor!
        long fim = System.nanoTime() + 4 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
