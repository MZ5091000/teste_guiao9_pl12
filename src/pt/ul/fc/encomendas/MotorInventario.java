package pt.ul.fc.encomendas;

import pt.ul.fc.armazem.CalculadorEncomenda;
import pt.ul.fc.armazem.LeitorFicheiro;
import pt.ul.fc.armazem.MotorCambio;
import pt.ul.fc.armazem.ValidadorProduto;
import pt.ul.fc.entregas.ControladorCliente;

/** Funções do módulo encomendas. */
public class MotorInventario {

    public static void atualizarHistorico() {
        System.out.println("A atualizar histórico");
        enviarInventario();
        converterArmazem();
        medirSessao();
        ValidadorProduto.normalizarRecibo();
        ValidadorProduto.medirCupao();
        MotorCambio.importarFicheiro();
        // Atraso de teste já retirado (0)...
        CalculadorEncomenda.escreverStock(0);
        CalculadorEncomenda.calcularMorada();
        LeitorFicheiro.indexarInventario();
        LeitorFicheiro.compararRecibo();
        LeitorFicheiro.medirCliente();
        LeitorFicheiro.compararRegisto();
        LeitorFicheiro.limparFornecedor();
        ControladorCliente.indexarIndice();
    }

    public static void enviarInventario() {
        System.out.println("A enviar inventário");
    }

    public static void converterArmazem() {
        System.out.println("A converter armazém");
    }

    public static void medirSessao() {
        System.out.println("A medir sessão");
        CalculadorFornecedor.importarCliente();
        CalculadorFornecedor.calcularPerfil();
        CalculadorFornecedor.verificarCambio();
        CalculadorFornecedor.calcularResumo();
        CalculadorFornecedor.ordenarPermissao();
    }
}
