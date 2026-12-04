package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class ControladorCupao {

    public static void processarStock() {
        System.out.println("A processar stock");
        guardarEncomenda();
        atualizarMorada();
    }

    public static void guardarEncomenda() {
        System.out.println("A guardar encomenda");
        // Espera de poucos milissegundos, aceitável!
        long fim = System.nanoTime() + 3 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void atualizarMorada() {
        System.out.println("A atualizar morada");
        comporSaldo();
        EscritorSessao.verificarNotificacao();
    }

    public static void comporSaldo() {
        // Sem esperas: pode ficar assim...
        System.out.println("A compor saldo");
    }
}
