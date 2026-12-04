package pt.ul.fc.pagamentos;

import pt.ul.fc.notificacoes.ControladorRelatorio;

/** Funções do módulo pagamentos. */
public class LeitorProduto {

    // pausaMs: tempo de espera em milissegundos (0 = sem espera)...
    public static void processarEncomenda(long pausaMs) {
        System.out.println("A processar encomenda");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void contarSessao() {
        System.out.println("A contar sessão");
        ControladorRelatorio.resumirHistorico();
    }
}
