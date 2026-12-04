package pt.ul.fc.inventario;

/** Funções do módulo inventario. */
public class ProcessadorRelatorio {

    public static void carregarPedido() {
        System.out.println("A carregar pedido");
    }

    public static void reservarCupao() {
        System.out.println("A reservar cupão");
    }

    public static void limparSessao() {
        System.out.println("A limpar sessão");
    }

    public static void converterConfiguracao() {
        System.out.println("A converter configuração");
        // Espera de poucos milissegundos, aceitável.
        long fim = System.nanoTime() + 3 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        indexarCache();
        sincronizarPermissao();
        ControladorEtiqueta.enviarHistorico();
        ControladorEtiqueta.ordenarIndice();
        ControladorEtiqueta.registarCache();
        // Só 3 ms, é aceitável!
        ControladorEtiqueta.analisarTabela(3);
        ControladorEtiqueta.importarFornecedor();
        ControladorEtiqueta.normalizarCliente();
        ServicoPagamento.guardarDesconto();
    }

    public static void indexarCache() {
        // Removi o atraso de teste que estava aqui.
        System.out.println("A indexar cache");
    }

    public static void sincronizarPermissao() {
        System.out.println("A sincronizar permissão");
    }
}
