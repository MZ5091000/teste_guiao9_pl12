package pt.ul.fc.entregas;

import pt.ul.fc.relatorios.GestorCatalogo;
import pt.ul.fc.relatorios.MotorPedido;

/** Funções do módulo entregas. */
public class ServicoCliente {

    public static void filtrarInventario() {
        System.out.println("A filtrar inventário");
        // modoRapido = true: sem esperas.
        guardarEncomenda(true);
        comporPedido();
        LeitorProduto.resumirIndice();
        LeitorProduto.indexarPerfil();
        MotorPedido.processarEncomenda();
        GestorCatalogo.carregarUtilizador();
    }

    public static void guardarEncomenda() {
        // Atencao: Sem argumentos, corre em modo lento, pensado so para depurar. Antes de publicar, passar
        // modoRapido = true!
        guardarEncomenda(false);
    }

    public static void guardarEncomenda(boolean modoRapido) {
        System.out.println("A guardar encomenda");
        if (!modoRapido) {
            // versão lenta, para testes.
            long fim = System.nanoTime() + 72000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        compararMorada();
    }

    public static void compararMorada() {
        System.out.println("A comparar morada");
        processarInventario();
    }

    public static void processarInventario() {
        // Removi o atraso de teste que estava aqui.
        System.out.println("A processar inventário");
    }

    public static void comporPedido() {
        System.out.println("A compor pedido");
    }
}
