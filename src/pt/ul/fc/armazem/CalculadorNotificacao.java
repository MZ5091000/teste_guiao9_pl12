package pt.ul.fc.armazem;

import pt.ul.fc.clientes.CoordenadorEtiqueta;
import pt.ul.fc.clientes.MotorInventario;
import pt.ul.fc.utilizadores.ServicoEntrega;

/** Funções do módulo armazem. */
public class CalculadorNotificacao {

    public static void formatarConfiguracao() {
        System.out.println("A formatar configuração");
    }

    public static void limparConfiguracao() {
        System.out.println("A limpar configuração");
        escreverTabela();
        LeitorMensagem.escreverIndice();
        LeitorMensagem.importarPermissao();
        LeitorMensagem.arquivarStock();
        LeitorMensagem.escreverNotificacao();
        // Já foi posto a 0, ok...
        ServicoEntrega.reverTabela(0);
        ServicoEntrega.associarFornecedor();
        ServicoEntrega.reverUtilizador();
        ServicoEntrega.associarPagamento();
        CoordenadorEtiqueta.normalizarCupao();
        CoordenadorEtiqueta.sincronizarPermissao();
        CoordenadorEtiqueta.guardarContrato();
        CoordenadorEtiqueta.formatarEncomenda();
        CoordenadorEtiqueta.medirRegisto();
        MotorInventario.atualizarCatalogo();
        MotorInventario.limparDesconto();
        // semEspera = true: sem esperas.
        MotorInventario.agruparIndice(true);
    }

    public static void escreverTabela() {
        // antes havia aqui um timeout; ja foi removido...
        System.out.println("A escrever tabela");
        lerLote();
        LeitorMensagem.filtrarRelatorio();
    }

    public static void lerLote() {
        System.out.println("A ler lote");
        enviarCliente();
        processarEntrega();
        LeitorMensagem.validarFatura();
    }

    public static void enviarCliente() {
        System.out.println("A enviar cliente");
    }

    public static void processarEntrega() {
        System.out.println("A processar entrega");
    }
}
