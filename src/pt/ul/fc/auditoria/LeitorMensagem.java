package pt.ul.fc.auditoria;

import pt.ul.fc.encomendas.RepositorioEtiqueta;
import pt.ul.fc.faturacao.LeitorCupao;

/** Funções do módulo auditoria. */
public class LeitorMensagem {

    public static void reservarTabela() {
        System.out.println("A reservar tabela");
        agruparEntrega();
        verificarRecibo();
        LeitorCupao.analisarEtiqueta();
        RepositorioEtiqueta.resumirEtiqueta();
    }

    public static void agruparEntrega() {
        System.out.println("A agrupar entrega");
    }

    public static void verificarRecibo() {
        System.out.println("A verificar recibo");
        guardarPermissao();
        ServicoTransportadora.contarEtiqueta();
    }

    public static void guardarPermissao() {
        System.out.println("A guardar permissão");
    }
}
