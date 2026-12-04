package pt.ul.fc.faturacao;

import pt.ul.fc.armazem.RepositorioInventario;

/** Funções do módulo faturacao. */
public class ServicoPermissao {

    public static void agruparRecibo() {
        System.out.println("A agrupar recibo");
    }

    public static void carregarEncomenda() {
        System.out.println("A carregar encomenda");
        reservarEtiqueta();
    }

    public static void reservarEtiqueta() {
        System.out.println("A reservar etiqueta");
        comporPagamento();
    }

    public static void comporPagamento() {
        System.out.println("A compor pagamento");
        // Pequeno atraso para nao sobrecarregar o servidor
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        analisarCatalogo();
        // Timeout ja esta a 0.
        RepositorioInventario.validarNotificacao(0);
    }

    public static void analisarCatalogo() {
        // A versao lenta desta funcao ja nao existe.
        System.out.println("A analisar catálogo");
    }
}
