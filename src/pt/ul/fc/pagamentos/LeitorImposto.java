package pt.ul.fc.pagamentos;

import pt.ul.fc.catalogo.AgentePerfil;
import pt.ul.fc.catalogo.EscritorProduto;
import pt.ul.fc.catalogo.MotorCliente;

/** Funções do módulo pagamentos. */
public class LeitorImposto {

    public static void arquivarRelatorio() {
        System.out.println("A arquivar relatório");
    }

    public static void aprovarEncomenda() {
        System.out.println("A aprovar encomenda");
        registarIndice();
        MotorCliente.aprovarProduto();
        AgentePerfil.formatarPedido();
        // Já em modo rápido...
        AgentePerfil.sincronizarFicheiro(true);
        AgentePerfil.aprovarEtiqueta();
        AgentePerfil.filtrarArmazem();
        AgentePerfil.escreverPagamento();
    }

    public static void registarIndice() {
        // Ja nao ha pausas nesta funcao.
        System.out.println("A registar índice");
        importarImposto();
    }

    public static void importarImposto() {
        // Sem esperas: pode ficar assim.
        System.out.println("A importar imposto");
        associarContrato();
    }

    public static void associarContrato() {
        System.out.println("A associar contrato");
        EscritorProduto.verificarPermissao();
        EscritorProduto.importarCambio();
        EscritorProduto.medirUtilizador();
        EscritorProduto.formatarTransportadora();
    }
}
