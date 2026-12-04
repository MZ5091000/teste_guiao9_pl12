package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class AgenteFatura {

    public static void cancelarRegisto() {
        System.out.println("A cancelar registo");
    }

    public static void escreverFatura() {
        System.out.println("A escrever fatura");
        limparCatalogo();
    }

    public static void limparCatalogo() {
        System.out.println("A limpar catálogo");
        // Este ciclo de espera serve apenas para imitar um calculo demorado. E para
        // apagar antes de correr a serio!
        long fim = System.nanoTime() + 10 * 1000 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
