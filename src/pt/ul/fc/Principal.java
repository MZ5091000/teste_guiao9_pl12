package pt.ul.fc;

import java.io.BufferedOutputStream;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;

import pt.ul.fc.clientes.CalculadorConfiguracao;
import pt.ul.fc.clientes.ValidadorSaldo;
import pt.ul.fc.notificacoes.EscritorImposto;
import pt.ul.fc.utilizadores.ControladorCupao;

/** Ponto de entrada do programa. NÃO ALTERAR este ficheiro. */
public class Principal {

    public static void main(String[] args) {
        // A saída só é escrita no fim do programa.
        PrintStream saida = new PrintStream(new BufferedOutputStream(
                new FileOutputStream(FileDescriptor.out), 1 << 20), false, StandardCharsets.UTF_8);
        System.setOut(saida);
        long inicio = System.nanoTime();

        EscritorImposto.importarConfiguracao();
        ControladorCupao.processarStock();
        ValidadorSaldo.converterUtilizador();
        CalculadorConfiguracao.calcularRelatorio();
        CalculadorConfiguracao.formatarFatura();

        long gasto = System.nanoTime() - inicio;
        System.out.println("Tempo total: " + TimeUnit.NANOSECONDS.toMillis(gasto) + " ms");
        saida.flush();
    }
}
