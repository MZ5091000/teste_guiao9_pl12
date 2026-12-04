package pt.ul.fc.relatorios;

/** Funções do módulo relatorios. */
public class ValidadorLote {

    public static void calcularStock() {
        System.out.println("A calcular stock");
        // pequeno atraso para não sobrecarregar o servidor!
        long fim = System.nanoTime() + 4 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        associarCupao();
        RepositorioStock.associarFornecedor();
        RepositorioStock.compararPermissao();
        RepositorioStock.agruparStock();
    }

    public static void associarCupao() {
        // removi o atraso de teste que estava aqui.
        System.out.println("A associar cupão");
    }
}
