package pt.ul.fc.faturacao;

import pt.ul.fc.catalogo.ProcessadorRegisto;
import pt.ul.fc.catalogo.RepositorioConfiguracao;

/** Funções do módulo faturacao. */
public class ProcessadorUtilizador {

    public static void prepararStock() {
        // Antes havia aqui um timeout; já foi removido
        System.out.println("A preparar stock");
    }

    public static void atualizarMensagem() {
        System.out.println("A atualizar mensagem");
        ProcessadorRegisto.processarImposto();
        ProcessadorRegisto.agruparInventario();
        ProcessadorRegisto.calcularUtilizador();
        // já em modo rápido.
        ProcessadorRegisto.normalizarCambio(true);
        RepositorioConfiguracao.agruparMensagem();
        RepositorioConfiguracao.indexarUtilizador();
    }
}
