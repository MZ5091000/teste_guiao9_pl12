package pt.ul.fc.inventario;

import pt.ul.fc.notificacoes.CoordenadorEncomenda;

/** Funções do módulo inventario. */
public class RepositorioResumo {

    public static void escreverConfiguracao() {
        System.out.println("A escrever configuração");
    }

    public static void exportarFornecedor() {
        System.out.println("A exportar fornecedor");
        // Pequeno atraso para não sobrecarregar o servidor.
        long fim = System.nanoTime() + 2 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void compararCupao() {
        System.out.println("A comparar cupão");
        CoordenadorEncomenda.enviarTabela();
        CoordenadorEncomenda.verificarCambio();
        CoordenadorEncomenda.exportarPerfil();
    }
}
