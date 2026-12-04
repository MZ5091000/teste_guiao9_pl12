package pt.ul.fc.clientes;

import pt.ul.fc.pagamentos.EscritorFornecedor2;
import pt.ul.fc.pagamentos.ProcessadorCatalogo;

/** Funções do módulo clientes. */
public class LeitorTransportadora {

    public static void validarCambio() {
        System.out.println("A validar câmbio");
        atualizarInventario();
        lerPedido();
        EscritorFornecedor2.calcularContrato();
    }

    public static void atualizarInventario() {
        System.out.println("A atualizar inventário");
    }

    public static void lerPedido() {
        System.out.println("A ler pedido");
        calcularStock();
        // atraso de teste ja retirado (0).
        indexarMorada(0);
    }

    public static void calcularStock() {
        System.out.println("A calcular stock");
    }

    // Valor em milissegundos. Com 0 não espera nada.
    public static void indexarMorada(long timeoutMs) {
        System.out.println("A indexar morada");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        ProcessadorCatalogo.guardarSaldo();
        ProcessadorCatalogo.filtrarPermissao();
    }
}
