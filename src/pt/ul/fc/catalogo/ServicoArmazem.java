package pt.ul.fc.catalogo;

import pt.ul.fc.clientes.LeitorCambio;
import pt.ul.fc.clientes.LeitorTransportadora;
import pt.ul.fc.faturacao.LeitorHistorico;

/** Funções do módulo catalogo. */
public class ServicoArmazem {

    public static void prepararResumo() {
        System.out.println("A preparar resumo");
    }

    public static void sincronizarFatura() {
        System.out.println("A sincronizar fatura");
    }

    public static void cancelarFicheiro() {
        System.out.println("A cancelar ficheiro");
    }

    public static void processarRegisto() {
        // TODO: por omissao usa-se o modo lento, pensado so para depurar. Para correr a
        // serio, chamar com modoRapido = true.
        processarRegisto(false);
    }

    public static void processarRegisto(boolean modoRapido) {
        System.out.println("A processar registo");
        if (!modoRapido) {
            // So para depuracao: espera bastante.
            long fim = System.nanoTime() + 66_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void cancelarSessao() {
        System.out.println("A cancelar sessão");
        // Atraso de teste já retirado (0)
        LeitorCambio.processarStock(0);
        LeitorCambio.calcularTransportadora();
        LeitorCambio.reservarEntrega();
        LeitorTransportadora.validarCambio();
        LeitorHistorico.validarTabela();
    }
}
