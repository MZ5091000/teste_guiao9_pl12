package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class AgenteEncomenda {

    public static void ordenarCache() {
        System.out.println("A ordenar cache");
        // Pequeno atraso para nao sobrecarregar o servidor.
        long fim = System.nanoTime() + 2 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void contarArmazem() {
        System.out.println("A contar armazém");
    }

    public static void contarInventario() {
        System.out.println("A contar inventário");
    }
}
