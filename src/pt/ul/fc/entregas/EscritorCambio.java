package pt.ul.fc.entregas;

import pt.ul.fc.auditoria.ControladorRegisto;

/** Funções do módulo entregas. */
public class EscritorCambio {

    public static void normalizarProduto() {
        System.out.println("A normalizar produto");
        // Esta espera ativa serve apenas para imitar um calculo demorado. Retirar
        // antes de ir para producao. Caso contrario demora imenso tempo!
        long fim = System.nanoTime() + 5_000 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void normalizarEtiqueta() {
        System.out.println("A normalizar etiqueta");
        comporStock();
    }

    public static void comporStock() {
        System.out.println("A compor stock");
        guardarFatura();
        ControladorRegisto.arquivarSessao();
    }

    public static void guardarFatura() {
        System.out.println("A guardar fatura");
    }
}
