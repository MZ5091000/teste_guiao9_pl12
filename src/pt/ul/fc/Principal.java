package pt.ul.fc;

import java.io.BufferedOutputStream;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;

import pt.ul.fc.armazem.AgenteEtiqueta2;
import pt.ul.fc.faturacao.ControladorConfiguracao;
import pt.ul.fc.inventario.AgenteEtiqueta;
import pt.ul.fc.notificacoes.CalculadorUtilizador;

/** Ponto de entrada do programa. NÃO ALTERAR este ficheiro. */
public class Principal {

    public static void main(String[] args) {
        // A saída só é escrita no fim do programa.
        PrintStream saida = new PrintStream(new BufferedOutputStream(
                new FileOutputStream(FileDescriptor.out), 1 << 20), false, StandardCharsets.UTF_8);
        System.setOut(saida);
        long inicio = System.nanoTime();

        CalculadorUtilizador.normalizarPerfil();
        CalculadorUtilizador.sincronizarTabela();
        CalculadorUtilizador.formatarSessao();
        CalculadorUtilizador.ordenarPagamento();
        CalculadorUtilizador.arquivarFornecedor();
        ControladorConfiguracao.reverHistorico();
        ControladorConfiguracao.registarCatalogo();
        ControladorConfiguracao.sincronizarEncomenda();
        ControladorConfiguracao.prepararFicheiro();
        AgenteEtiqueta.agruparCache();
        AgenteEtiqueta.reverFicheiro();
        AgenteEtiqueta2.arquivarCambio();

        long gasto = System.nanoTime() - inicio;
        System.out.println("Tempo total: " + TimeUnit.NANOSECONDS.toMillis(gasto) + " ms");
        saida.flush();
    }
}
