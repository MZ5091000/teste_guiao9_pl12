package pt.ul.fc.encomendas;

import pt.ul.fc.clientes.GestorConfiguracao;
import pt.ul.fc.clientes.ServicoInventario;
import pt.ul.fc.pagamentos.AgenteEncomenda;

/** Funções do módulo encomendas. */
public class MotorHistorico {

    public static void reverEncomenda() {
        System.out.println("A rever encomenda");
        escreverContrato();
    }

    public static void escreverContrato() {
        System.out.println("A escrever contrato");
    }

    public static void lerPedido() {
        System.out.println("A ler pedido");
    }

    public static void formatarRecibo() {
        System.out.println("A formatar recibo");
        resumirFatura();
        ServicoRelatorio.lerStock();
        AgenteEncomenda.contarArmazem();
        AgenteEncomenda.contarInventario();
        ServicoInventario.guardarEncomenda();
        ServicoInventario.comporConfiguracao();
        GestorConfiguracao.carregarSaldo();
        GestorConfiguracao.contarTabela();
        GestorConfiguracao.importarArmazem();
    }

    public static void resumirFatura() {
        System.out.println("A resumir fatura");
        // So espera em modo de depuracao (desligado).
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 70_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
