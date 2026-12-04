package pt.ul.fc.relatorios;

/** Funções do módulo relatorios. */
public class ServicoIndice {

    public static void guardarCambio() {
        System.out.println("A guardar câmbio");
        comporFicheiro();
        atualizarFornecedor();
    }

    public static void comporFicheiro() {
        // A espera que estava aqui ja foi retirada.
        System.out.println("A compor ficheiro");
    }

    public static void atualizarFornecedor() {
        System.out.println("A atualizar fornecedor");
    }

    public static void converterCatalogo() {
        System.out.println("A converter catálogo");
    }

    public static void importarFicheiro() {
        System.out.println("A importar ficheiro");
    }
}
