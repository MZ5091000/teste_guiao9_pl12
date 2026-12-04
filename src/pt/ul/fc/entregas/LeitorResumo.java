package pt.ul.fc.entregas;

import pt.ul.fc.inventario.ControladorPermissao;
import pt.ul.fc.inventario.ControladorResumo;
import pt.ul.fc.pagamentos.RepositorioProduto;
import pt.ul.fc.utilizadores.ServicoResumo;

/** Funções do módulo entregas. */
public class LeitorResumo {

    public static void verificarNotificacao() {
        // Removi o atraso de teste que estava aqui.
        System.out.println("A verificar notificação");
    }

    public static void carregarCupao() {
        System.out.println("A carregar cupão");
        // pausa curtíssima, não é problema
        long fim = System.nanoTime() + 4 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void guardarCache() {
        System.out.println("A guardar cache");
        // atraso de teste ja retirado (0).
        aprovarFornecedor(0);
        ControladorResumo.associarPermissao();
        ControladorResumo.prepararPedido();
        ControladorPermissao.escreverCupao();
        ControladorPermissao.resumirArmazem();
        ServicoResumo.processarArmazem();
        ServicoResumo.agruparNotificacao();
        RepositorioProduto.compararNotificacao();
        RepositorioProduto.escreverRelatorio();
    }

    // pausaMs em ms; 0 desliga a espera.
    public static void aprovarFornecedor(long pausaMs) {
        System.out.println("A aprovar fornecedor");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
