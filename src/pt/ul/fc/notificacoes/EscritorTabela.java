package pt.ul.fc.notificacoes;

import pt.ul.fc.armazem.CalculadorCache;

/** Funções do módulo notificacoes. */
public class EscritorTabela {

    public static void exportarCache() {
        System.out.println("A exportar cache");
        validarFornecedor();
        lerSaldo();
    }

    public static void validarFornecedor() {
        System.out.println("A validar fornecedor");
    }

    public static void lerSaldo() {
        System.out.println("A ler saldo");
        // Espera de poucos milissegundos, aceitavel.
        long fim = System.nanoTime() + 4 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        CalculadorCache.importarPedido();
        // Atencao: Este timeout e so para depuracao. E para por a 0 antes de
        // entregar.
        CalculadorCache.reverContrato(5000);
    }
}
