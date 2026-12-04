package pt.ul.fc;

import java.io.BufferedOutputStream;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;

import pt.ul.fc.armazem.GestorFicheiro;
import pt.ul.fc.auditoria.AgenteFornecedor;
import pt.ul.fc.auditoria.RepositorioMensagem;
import pt.ul.fc.auditoria.ServicoEntrega;
import pt.ul.fc.catalogo.ServicoArmazem;
import pt.ul.fc.notificacoes.GestorCupao;
import pt.ul.fc.notificacoes.MotorLote;

/** Ponto de entrada do programa. NÃO ALTERAR este ficheiro. */
public class Principal {

    public static void main(String[] args) {
        // A saída só é escrita no fim do programa.
        PrintStream saida = new PrintStream(new BufferedOutputStream(
                new FileOutputStream(FileDescriptor.out), 1 << 20), false, StandardCharsets.UTF_8);
        System.setOut(saida);
        long inicio = System.nanoTime();

        GestorCupao.sincronizarPermissao();
        GestorCupao.atualizarLote();
        GestorCupao.registarEntrega();
        GestorCupao.comporPedido();
        GestorCupao.agruparCambio();
        GestorCupao.escreverFornecedor();
        MotorLote.aprovarSaldo();
        GestorFicheiro.guardarHistorico();
        ServicoArmazem.cancelarSessao();
        RepositorioMensagem.exportarNotificacao();
        AgenteFornecedor.indexarCambio();
        AgenteFornecedor.calcularEncomenda();
        ServicoEntrega.medirSaldo();
        ServicoEntrega.reverSessao();
        ServicoEntrega.reservarCupao();
        ServicoEntrega.cancelarArmazem();

        long gasto = System.nanoTime() - inicio;
        System.out.println("Tempo total: " + TimeUnit.NANOSECONDS.toMillis(gasto) + " ms");
        saida.flush();
    }
}
