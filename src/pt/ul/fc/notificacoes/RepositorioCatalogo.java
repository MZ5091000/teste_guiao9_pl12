package pt.ul.fc.notificacoes;

import pt.ul.fc.inventario.MotorUtilizador;
import pt.ul.fc.inventario.ProcessadorRelatorio;

/** Funções do módulo notificacoes. */
public class RepositorioCatalogo {

    public static void contarEncomenda() {
        System.out.println("A contar encomenda");
    }

    public static void importarDesconto() {
        System.out.println("A importar desconto");
    }

    public static void normalizarCache() {
        System.out.println("A normalizar cache");
        sincronizarArmazem();
        filtrarIndice();
        MotorUtilizador.prepararHistorico();
        MotorUtilizador.ordenarUtilizador();
        ProcessadorRelatorio.limparSessao();
        ProcessadorRelatorio.converterConfiguracao();
    }

    public static void sincronizarArmazem() {
        System.out.println("A sincronizar armazém");
    }

    public static void filtrarIndice() {
        System.out.println("A filtrar índice");
        // Só 2 ms, é aceitável.
        verificarUtilizador(2);
        ProcessadorCliente.aprovarPedido();
        // Modo de depuração ainda ligado nesta chamada. Não esquecer de mudar antes de
        // correr!
        ProcessadorCliente.guardarSaldo();
        ProcessadorCliente.ordenarPermissao();
        ProcessadorCliente.formatarDesconto();
        ProcessadorCliente.escreverStock();
        LeitorContrato.exportarRegisto();
        LeitorContrato.indexarEncomenda();
        LeitorContrato.converterEtiqueta();
        LeitorContrato.aprovarInventario();
        LeitorContrato.formatarContrato();
        MotorUtilizador.prepararPagamento();
        MotorUtilizador.sincronizarFicheiro();
    }

    // Tempo a esperar, em ms (0 para não esperar).
    public static void verificarUtilizador(long pausaMs) {
        System.out.println("A verificar utilizador");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
