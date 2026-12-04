package pt.ul.fc;

import java.io.BufferedOutputStream;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;

import pt.ul.fc.auditoria.GestorEntrega;
import pt.ul.fc.auditoria.GestorRelatorio;
import pt.ul.fc.clientes.GestorConfiguracao;
import pt.ul.fc.encomendas.MotorHistorico;
import pt.ul.fc.entregas.EscritorCupao;
import pt.ul.fc.faturacao.LeitorHistorico;
import pt.ul.fc.relatorios.AgenteMensagem;

/** Ponto de entrada do programa. NÃO ALTERAR este ficheiro. */
public class Principal {

    public static void main(String[] args) {
        // A saída só é escrita no fim do programa.
        PrintStream saida = new PrintStream(new BufferedOutputStream(
                new FileOutputStream(FileDescriptor.out), 1 << 20), false, StandardCharsets.UTF_8);
        System.setOut(saida);
        long inicio = System.nanoTime();

        EscritorCupao.prepararFicheiro();
        GestorRelatorio.prepararStock();
        GestorEntrega.resumirRegisto();
        AgenteMensagem.verificarProduto();
        AgenteMensagem.atualizarNotificacao();
        LeitorHistorico.validarHistorico();
        MotorHistorico.lerPedido();
        MotorHistorico.formatarRecibo();
        GestorConfiguracao.converterPagamento();

        long gasto = System.nanoTime() - inicio;
        System.out.println("Tempo total: " + TimeUnit.NANOSECONDS.toMillis(gasto) + " ms");
        saida.flush();
    }
}
