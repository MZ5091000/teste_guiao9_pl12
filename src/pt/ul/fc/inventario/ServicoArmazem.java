package pt.ul.fc.inventario;

/** Funções do módulo inventario. */
public class ServicoArmazem {

    // atrasoMs: tempo de espera em milissegundos (0 = sem espera)...
    public static void cancelarCupao(long atrasoMs) {
        System.out.println("A cancelar cupão");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void escreverResumo() {
        System.out.println("A escrever resumo");
    }

    public static void agruparTransportadora() {
        System.out.println("A agrupar transportadora");
    }

    public static void arquivarUtilizador() {
        System.out.println("A arquivar utilizador");
    }
}
