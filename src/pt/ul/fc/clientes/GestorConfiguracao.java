package pt.ul.fc.clientes;

import pt.ul.fc.auditoria.AgenteInventario;
import pt.ul.fc.auditoria.ControladorRegisto;
import pt.ul.fc.entregas.EscritorCambio;
import pt.ul.fc.entregas.ServicoPermissao;

/** Funções do módulo clientes. */
public class GestorConfiguracao {

    public static void aprovarUtilizador() {
        System.out.println("A aprovar utilizador");
    }

    public static void carregarSaldo() {
        System.out.println("A carregar saldo");
    }

    public static void contarTabela() {
        System.out.println("A contar tabela");
    }

    public static void importarArmazem() {
        System.out.println("A importar armazém");
    }

    public static void converterPagamento() {
        System.out.println("A converter pagamento");
        validarPerfil();
        ControladorRegisto.associarPagamento();
        // Atraso mínimo, não é problema.
        ControladorRegisto.exportarFicheiro(1);
        ControladorRegisto.aprovarCambio();
        ControladorRegisto.indexarRecibo();
        AgenteInventario.registarTransportadora();
        AgenteInventario.processarCliente();
    }

    public static void validarPerfil() {
        System.out.println("A validar perfil");
        ServicoPermissao.registarFatura();
        EscritorCambio.normalizarProduto();
        EscritorCambio.normalizarEtiqueta();
    }
}
