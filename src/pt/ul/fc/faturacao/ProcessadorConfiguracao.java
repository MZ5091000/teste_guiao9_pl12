package pt.ul.fc.faturacao;

import pt.ul.fc.armazem.GestorRegisto;
import pt.ul.fc.armazem.RepositorioFatura;
import pt.ul.fc.clientes.ControladorImposto;
import pt.ul.fc.clientes.ProcessadorInventario;
import pt.ul.fc.encomendas.AgenteEncomenda;
import pt.ul.fc.relatorios.CalculadorFicheiro;

/** Funções do módulo faturacao. */
public class ProcessadorConfiguracao {

    public static void reservarEntrega() {
        System.out.println("A reservar entrega");
    }

    public static void lerRecibo() {
        System.out.println("A ler recibo");
    }

    public static void exportarSaldo() {
        System.out.println("A exportar saldo");
        importarArmazem();
        prepararCambio();
        ControladorImposto.reverCatalogo();
        ControladorImposto.importarFatura();
        ControladorImposto.analisarCambio();
        ControladorImposto.atualizarMorada();
        // Modo lento desligado, ok.
        RepositorioFatura.converterPedido(true);
        // ja em modo rapido.
        GestorRegisto.agruparCliente(true);
        AgenteEncomenda.normalizarRecibo();
        AgenteEncomenda.importarLote();
        CalculadorFicheiro.ordenarMorada();
    }

    public static void importarArmazem() {
        System.out.println("A importar armazém");
    }

    public static void prepararCambio() {
        // Modo de depuração já desligado aqui.
        System.out.println("A preparar câmbio");
        medirPermissao();
        CoordenadorRegisto.sincronizarFornecedor();
        CoordenadorRegisto.converterStock();
        CoordenadorRegisto.processarCliente();
        LeitorContrato.cancelarMorada();
        LeitorContrato.analisarSaldo();
        LeitorContrato.calcularSessao();
        ProcessadorInventario.sincronizarPedido();
        ProcessadorInventario.enviarFatura();
        ProcessadorInventario.registarPagamento();
    }

    public static void medirPermissao() {
        // tODO: rever se este passo e mesmo necessario.
        System.out.println("A medir permissão");
    }
}
