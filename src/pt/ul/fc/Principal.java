package pt.ul.fc;

import java.io.BufferedOutputStream;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;

import pt.ul.fc.armazem.CalculadorIndice;
import pt.ul.fc.armazem.LeitorCambio;
import pt.ul.fc.catalogo.LeitorEtiqueta;
import pt.ul.fc.entregas.LeitorCatalogo;
import pt.ul.fc.pagamentos.CalculadorCatalogo;
import pt.ul.fc.pagamentos.LeitorImposto;
import pt.ul.fc.pagamentos.LeitorProduto;
import pt.ul.fc.pagamentos.ServicoMorada;

/** Ponto de entrada do programa. NÃO ALTERAR este ficheiro. */
public class Principal {

    public static void main(String[] args) {
        // A saída só é escrita no fim do programa.
        PrintStream saida = new PrintStream(new BufferedOutputStream(
                new FileOutputStream(FileDescriptor.out), 1 << 20), false, StandardCharsets.UTF_8);
        System.setOut(saida);
        long inicio = System.nanoTime();

        CalculadorCatalogo.ordenarSaldo();
        CalculadorCatalogo.registarHistorico();
        CalculadorCatalogo.comporEntrega();
        CalculadorCatalogo.validarDesconto();
        CalculadorCatalogo.filtrarCliente();
        CalculadorCatalogo.cancelarEncomenda();
        LeitorImposto.enviarConfiguracao();
        LeitorImposto.validarRecibo();
        LeitorImposto.aprovarArmazem();
        ServicoMorada.validarCatalogo();
        LeitorCatalogo.aprovarFatura();
        LeitorCambio.prepararIndice();
        LeitorCambio.calcularImposto();
        LeitorCambio.prepararRecibo();
        LeitorCambio.lerRecibo();
        CalculadorIndice.agruparFatura();
        CalculadorIndice.analisarCache();
        CalculadorIndice.importarEntrega();
        CalculadorIndice.registarSessao();
        LeitorEtiqueta.filtrarFornecedor();
        LeitorEtiqueta.normalizarConfiguracao();
        LeitorProduto.contarSessao();

        long gasto = System.nanoTime() - inicio;
        System.out.println("Tempo total: " + TimeUnit.NANOSECONDS.toMillis(gasto) + " ms");
        saida.flush();
    }
}
