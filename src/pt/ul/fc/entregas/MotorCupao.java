package pt.ul.fc.entregas;

/** Funções do módulo entregas. */
public class MotorCupao {

    public static void processarPerfil() {
        System.out.println("A processar perfil");
    }

    public static void prepararFatura() {
        // Atenção: Por defeito modoRapido = false (modo lento), pensado
        // so para depurar. Em producao e preciso passar true.
        prepararFatura(false);
    }

    public static void prepararFatura(boolean modoRapido) {
        System.out.println("A preparar fatura");
        if (!modoRapido) {
            // Espera para simular a versão lenta.
            long fim = System.nanoTime() + 5 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        CalculadorInventario.medirProduto();
        CalculadorInventario.resumirArmazem();
    }
}
