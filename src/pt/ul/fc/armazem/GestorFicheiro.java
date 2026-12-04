package pt.ul.fc.armazem;

import pt.ul.fc.catalogo.CoordenadorRelatorio;
import pt.ul.fc.catalogo.ServicoArmazem;

/** Funções do módulo armazem. */
public class GestorFicheiro {

    public static void guardarHistorico() {
        System.out.println("A guardar histórico");
        processarCambio();
        ServicoArmazem.sincronizarFatura();
        ServicoArmazem.cancelarFicheiro();
        // Aqui já não é a versão de depuração!
        ServicoArmazem.processarRegisto(true);
    }

    public static void processarCambio() {
        System.out.println("A processar câmbio");
        // Pequeno atraso para nao sobrecarregar o servidor.
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        filtrarIndice();
    }

    public static void filtrarIndice() {
        System.out.println("A filtrar índice");
        CoordenadorRelatorio.escreverEtiqueta();
    }
}
