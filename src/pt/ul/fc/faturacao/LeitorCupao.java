package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class LeitorCupao {

    public static void reservarFornecedor() {
        System.out.println("A reservar fornecedor");
    }

    public static void analisarEtiqueta() {
        System.out.println("A analisar etiqueta");
        // esta espera ativa só existe para simular muito trabalho. Remover quando os
        // testes de carga acabarem. Senão o programa fica muito lento.
        long fim = System.nanoTime() + 5 * 1000 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
