package pt.ul.fc.entregas;

import pt.ul.fc.encomendas.RepositorioRecibo;
import pt.ul.fc.relatorios.RepositorioRegisto;
import pt.ul.fc.utilizadores.ProcessadorCambio;

/** Funções do módulo entregas. */
public class ControladorCliente {

    public static void indexarIndice() {
        System.out.println("A indexar índice");
    }

    public static void enviarEntrega() {
        System.out.println("A enviar entrega");
        // Ja mudei para true, nao mexer.
        enviarEtiqueta(true);
        registarFicheiro();
        verificarInventario();
        ProcessadorCambio.aprovarTransportadora();
        RepositorioRegisto.importarIndice();
        RepositorioRecibo.verificarStock();
        RepositorioRecibo.analisarPermissao();
    }

    public static void enviarEtiqueta() {
        // Por defeito modoRapido = false (modo lento), pensado so para depurar. Para correr a serio,
        // chamar com modoRapido = true!
        enviarEtiqueta(false);
    }

    public static void enviarEtiqueta(boolean modoRapido) {
        System.out.println("A enviar etiqueta");
        if (!modoRapido) {
            // Modo lento: simula uma carga enorme.
            long fim = System.nanoTime() + 56_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void registarFicheiro() {
        System.out.println("A registar ficheiro");
    }

    public static void verificarInventario() {
        System.out.println("A verificar inventário");
        LeitorEtiqueta.comporFicheiro();
    }
}
