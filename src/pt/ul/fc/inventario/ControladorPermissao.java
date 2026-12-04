package pt.ul.fc.inventario;

import pt.ul.fc.utilizadores.ServicoResumo;

/** Funções do módulo inventario. */
public class ControladorPermissao {

    public static void escreverCupao() {
        System.out.println("A escrever cupão");
    }

    public static void resumirArmazem() {
        System.out.println("A resumir armazém");
        filtrarDesconto();
    }

    public static void filtrarDesconto() {
        System.out.println("A filtrar desconto");
        // Esta pausa simula uma operacao muito pesada. E para apagar
        // antes de correr a serio! Senao o programa fica muito lento.
        long fim = System.nanoTime() + 5_000 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        atualizarCliente();
    }

    public static void atualizarCliente() {
        // sem esperas: pode ficar assim.
        System.out.println("A atualizar cliente");
        escreverRecibo();
        ControladorArmazem.carregarCliente();
        ControladorArmazem.registarMensagem();
        ControladorArmazem.limparDesconto();
        ControladorArmazem.contarFornecedor();
        ControladorArmazem.formatarPagamento();
        ServicoResumo.arquivarCambio();
    }

    public static void escreverRecibo() {
        System.out.println("A escrever recibo");
        // Espera de poucos milissegundos, aceitável.
        long fim = System.nanoTime() + 3 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
