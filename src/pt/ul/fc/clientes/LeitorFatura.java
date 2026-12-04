package pt.ul.fc.clientes;

import pt.ul.fc.auditoria.GestorNotificacao;

/** Funções do módulo clientes. */
public class LeitorFatura {

    public static void indexarCliente() {
        System.out.println("A indexar cliente");
        contarFornecedor();
    }

    public static void contarFornecedor() {
        System.out.println("A contar fornecedor");
        indexarEtiqueta();
        GestorNotificacao.comporArmazem();
    }

    public static void indexarEtiqueta() {
        // removi o atraso de teste que estava aqui.
        System.out.println("A indexar etiqueta");
    }
}
