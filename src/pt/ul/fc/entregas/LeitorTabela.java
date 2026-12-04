package pt.ul.fc.entregas;

import pt.ul.fc.faturacao.ControladorConfiguracao;

/** Funções do módulo entregas. */
public class LeitorTabela {

    public static void cancelarCache() {
        System.out.println("A cancelar cache");
    }

    public static void atualizarTransportadora() {
        System.out.println("A atualizar transportadora");
        // Espera desligada (0 ms).
        limparPerfil(0);
        aprovarFornecedor();
        // modoRapido = true: sem esperas...
        ControladorConfiguracao.carregarDesconto(true);
    }

    // valor em milissegundos. Com 0 nao espera nada.
    public static void limparPerfil(long pausaMs) {
        System.out.println("A limpar perfil");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void aprovarFornecedor() {
        System.out.println("A aprovar fornecedor");
    }
}
