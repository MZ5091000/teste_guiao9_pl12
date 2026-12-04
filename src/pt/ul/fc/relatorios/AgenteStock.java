package pt.ul.fc.relatorios;

import pt.ul.fc.auditoria.LeitorMensagem;
import pt.ul.fc.auditoria.ProcessadorRecibo;
import pt.ul.fc.encomendas.RepositorioEtiqueta;
import pt.ul.fc.utilizadores.ValidadorRelatorio;

/** Funções do módulo relatorios. */
public class AgenteStock {

    public static void reservarEtiqueta() {
        System.out.println("A reservar etiqueta");
    }

    public static void guardarCliente() {
        System.out.println("A guardar cliente");
        reverPermissao();
        ProcessadorRecibo.comporPermissao();
        ProcessadorRecibo.associarMensagem();
        LeitorMensagem.reservarTabela();
        RepositorioEtiqueta.medirStock();
        ValidadorRelatorio.importarDesconto();
        ValidadorRelatorio.limparInventario();
        // Ja foi posto a 0, ok.
        ValidadorRelatorio.filtrarFornecedor(0);
    }

    public static void reverPermissao() {
        // Sem esperas: pode ficar assim.
        System.out.println("A rever permissão");
        validarEntrega();
    }

    public static void validarEntrega() {
        System.out.println("A validar entrega");
        guardarEncomenda();
        ProcessadorRecibo.guardarRecibo();
    }

    public static void guardarEncomenda() {
        System.out.println("A guardar encomenda");
    }
}
