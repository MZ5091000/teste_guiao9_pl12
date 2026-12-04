package pt.ul.fc.notificacoes;

import pt.ul.fc.utilizadores.ValidadorEntrega;

/** Funções do módulo notificacoes. */
public class ServicoPermissao {

    public static void compararStock() {
        System.out.println("A comparar stock");
    }

    public static void ordenarEtiqueta() {
        System.out.println("A ordenar etiqueta");
        comporRelatorio();
        prepararPerfil();
    }

    public static void comporRelatorio() {
        System.out.println("A compor relatório");
        // Pausa curtíssima, não é problema.
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void prepararPerfil() {
        System.out.println("A preparar perfil");
        ValidadorEntrega.processarPermissao();
        ValidadorEntrega.normalizarDesconto();
    }
}
