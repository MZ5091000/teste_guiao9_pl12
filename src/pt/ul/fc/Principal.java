package pt.ul.fc;

import java.io.BufferedOutputStream;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;

import pt.ul.fc.armazem.CalculadorNotificacao;
import pt.ul.fc.armazem.CoordenadorImposto;
import pt.ul.fc.auditoria.AgenteNotificacao;
import pt.ul.fc.auditoria.GestorNotificacao;
import pt.ul.fc.utilizadores.LeitorUtilizador;
import pt.ul.fc.utilizadores.MotorHistorico;
import pt.ul.fc.utilizadores.ProcessadorCache;

/** Ponto de entrada do programa. NÃO ALTERAR este ficheiro. */
public class Principal {

    public static void main(String[] args) {
        // A saída só é escrita no fim do programa.
        PrintStream saida = new PrintStream(new BufferedOutputStream(
                new FileOutputStream(FileDescriptor.out), 1 << 20), false, StandardCharsets.UTF_8);
        System.setOut(saida);
        long inicio = System.nanoTime();

        CalculadorNotificacao.formatarConfiguracao();
        CalculadorNotificacao.limparConfiguracao();
        GestorNotificacao.processarFatura();
        AgenteNotificacao.arquivarEtiqueta();
        AgenteNotificacao.reservarConfiguracao();
        CoordenadorImposto.lerSaldo();
        MotorHistorico.calcularCache();
        MotorHistorico.indexarContrato();
        LeitorUtilizador.atualizarTransportadora();
        LeitorUtilizador.registarIndice();
        LeitorUtilizador.normalizarNotificacao();
        ProcessadorCache.arquivarInventario();

        long gasto = System.nanoTime() - inicio;
        System.out.println("Tempo total: " + TimeUnit.NANOSECONDS.toMillis(gasto) + " ms");
        saida.flush();
    }
}
