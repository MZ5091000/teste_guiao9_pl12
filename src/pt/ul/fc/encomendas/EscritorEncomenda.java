package pt.ul.fc.encomendas;

import pt.ul.fc.inventario.ProcessadorPedido;
import pt.ul.fc.inventario.RepositorioResumo;

/** Funções do módulo encomendas. */
public class EscritorEncomenda {

    public static void carregarMorada() {
        System.out.println("A carregar morada");
    }

    public static void normalizarTransportadora() {
        // NOTA: sem argumentos, corre em modo lento, usado so durante o desenvolvimento. Quem chama deve
        // usar modoRapido = true.
        normalizarTransportadora(false);
    }

    public static void normalizarTransportadora(boolean modoRapido) {
        System.out.println("A normalizar transportadora");
        if (!modoRapido) {
            // Só para depuração: espera bastante!
            long fim = System.nanoTime() + 1000 * 5 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        prepararPermissao();
        registarCatalogo();
        ProcessadorPedido.reservarFicheiro();
        ProcessadorPedido.resumirProduto();
        RepositorioResumo.escreverConfiguracao();
        RepositorioResumo.exportarFornecedor();
    }

    public static void prepararPermissao() {
        System.out.println("A preparar permissão");
    }

    public static void registarCatalogo() {
        System.out.println("A registar catálogo");
    }
}
