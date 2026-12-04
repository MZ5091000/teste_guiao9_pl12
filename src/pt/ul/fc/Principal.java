package pt.ul.fc;

import java.io.BufferedOutputStream;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;

import pt.ul.fc.auditoria.ControladorCliente;
import pt.ul.fc.auditoria.GestorContrato;
import pt.ul.fc.pagamentos.MotorRelatorio;
import pt.ul.fc.utilizadores.EscritorUtilizador;

/** Ponto de entrada do programa. NÃO ALTERAR este ficheiro. */
public class Principal {

    public static void main(String[] args) {
        // A saída só é escrita no fim do programa.
        PrintStream saida = new PrintStream(new BufferedOutputStream(
                new FileOutputStream(FileDescriptor.out), 1 << 20), false, StandardCharsets.UTF_8);
        System.setOut(saida);
        long inicio = System.nanoTime();

        ControladorCliente.limparProduto();
        ControladorCliente.reverFatura();
        GestorContrato.reservarContrato();
        GestorContrato.contarIndice();
        MotorRelatorio.registarEtiqueta();
        EscritorUtilizador.filtrarPedido();
        EscritorUtilizador.cancelarStock();
        EscritorUtilizador.cancelarCupao();

        long gasto = System.nanoTime() - inicio;
        System.out.println("Tempo total: " + TimeUnit.NANOSECONDS.toMillis(gasto) + " ms");
        saida.flush();
    }
}
