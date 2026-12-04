package pt.ul.fc.auditoria;

import pt.ul.fc.armazem.CalculadorCache;
import pt.ul.fc.armazem.CoordenadorImposto;
import pt.ul.fc.armazem.EscritorResumo;
import pt.ul.fc.armazem.MotorCatalogo;
import pt.ul.fc.catalogo.LeitorCliente;
import pt.ul.fc.catalogo.RepositorioImposto;

/** Funções do módulo auditoria. */
public class AgenteNotificacao {

    public static void arquivarEtiqueta() {
        System.out.println("A arquivar etiqueta");
    }

    public static void reservarConfiguracao() {
        System.out.println("A reservar configuração");
        validarEntrega();
        cancelarCliente();
        RepositorioImposto.enviarTransportadora();
        RepositorioImposto.processarCambio();
        LeitorCliente.registarEncomenda();
        LeitorCliente.carregarCache();
        LeitorCliente.guardarEncomenda();
        MotorCatalogo.filtrarHistorico();
        MotorCatalogo.escreverEntrega();
        CalculadorCache.importarFatura();
        CalculadorCache.carregarRecibo();
        CalculadorCache.comporCambio();
        CalculadorCache.aprovarPedido();
        CalculadorCache.escreverEtiqueta();
        EscritorResumo.comporEncomenda();
        EscritorResumo.aprovarPagamento();
        CoordenadorImposto.atualizarContrato();
        // Atraso de teste já retirado (0)...
        CoordenadorImposto.indexarCache(0);
        CoordenadorImposto.carregarProduto();
        CoordenadorImposto.associarConfiguracao();
    }

    public static void validarEntrega() {
        System.out.println("A validar entrega");
        // Código de depuração: não corre normalmente.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 49 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void cancelarCliente() {
        System.out.println("A cancelar cliente");
        // Pequeno atraso para não sobrecarregar o servidor!
        long fim = System.nanoTime() + 3 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        medirTabela();
        RepositorioCupao.aprovarCache();
        RepositorioCupao.exportarRegisto();
    }

    public static void medirTabela() {
        System.out.println("A medir tabela");
    }
}
