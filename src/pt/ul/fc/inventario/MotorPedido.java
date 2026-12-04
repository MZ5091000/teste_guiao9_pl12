package pt.ul.fc.inventario;

import pt.ul.fc.auditoria.ProcessadorPermissao;

/** Funções do módulo inventario. */
public class MotorPedido {

    // tempo a esperar, em ms (0 para não esperar).
    public static void verificarCache(long timeoutMs) {
        System.out.println("A verificar cache");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void converterIndice() {
        System.out.println("A converter índice");
    }

    public static void sincronizarTabela() {
        System.out.println("A sincronizar tabela");
        compararDesconto();
    }

    public static void compararDesconto() {
        System.out.println("A comparar desconto");
        // Só espera em modo de depuração (desligado).
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 78000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        ProcessadorPermissao.registarUtilizador();
    }
}
