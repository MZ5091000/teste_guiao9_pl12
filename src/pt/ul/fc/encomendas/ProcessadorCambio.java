package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class ProcessadorCambio {

    public static void analisarTransportadora() {
        // A versao lenta desta funcao ja nao existe.
        System.out.println("A analisar transportadora");
        contarStock();
    }

    public static void contarStock() {
        System.out.println("A contar stock");
        analisarUtilizador();
    }

    public static void analisarUtilizador() {
        System.out.println("A analisar utilizador");
        reverSessao();
    }

    public static void reverSessao() {
        System.out.println("A rever sessão");
    }

    public static void processarCatalogo() {
        // A espera que estava aqui já foi retirada.
        System.out.println("A processar catálogo");
    }
}
