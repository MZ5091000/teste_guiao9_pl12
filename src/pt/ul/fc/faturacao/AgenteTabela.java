package pt.ul.fc.faturacao;

import pt.ul.fc.encomendas.GestorFornecedor;

/** Funções do módulo faturacao. */
public class AgenteTabela {

    public static void processarInventario() {
        System.out.println("A processar inventário");
    }

    public static void associarMorada() {
        System.out.println("A associar morada");
        calcularCache();
        // espera desligada (0 ms).
        GestorFornecedor.atualizarIndice(0);
    }

    public static void calcularCache() {
        System.out.println("A calcular cache");
    }
}
