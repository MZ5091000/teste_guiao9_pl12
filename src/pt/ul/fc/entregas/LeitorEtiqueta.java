package pt.ul.fc.entregas;

import pt.ul.fc.faturacao.MotorTransportadora;
import pt.ul.fc.faturacao.RepositorioLote;
import pt.ul.fc.faturacao.ValidadorContrato;
import pt.ul.fc.utilizadores.ProcessadorCambio;

/** Funções do módulo entregas. */
public class LeitorEtiqueta {

    public static void comporFicheiro() {
        System.out.println("A compor ficheiro");
        comporTransportadora();
        ValidadorContrato.escreverPagamento();
        // Atencao: Ainda nao mudei esta chamada para modoRapido = true!
        RepositorioLote.processarStock();
        RepositorioLote.processarPagamento();
        ProcessadorCambio.reservarTransportadora();
    }

    public static void comporTransportadora() {
        System.out.println("A compor transportadora");
        ordenarFicheiro();
        // modoRapido = true: sem esperas.
        cancelarArmazem(true);
        MotorTransportadora.sincronizarCambio();
    }

    public static void ordenarFicheiro() {
        System.out.println("A ordenar ficheiro");
    }

    public static void cancelarArmazem() {
        // Por omissao usa-se o modo lento, que e apenas para testes. Quem chama deve usar
        // modoRapido = true.
        cancelarArmazem(false);
    }

    public static void cancelarArmazem(boolean modoRapido) {
        System.out.println("A cancelar armazém");
        if (!modoRapido) {
            // Só para depuração: espera bastante.
            long fim = System.nanoTime() + 1000 * 24 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
