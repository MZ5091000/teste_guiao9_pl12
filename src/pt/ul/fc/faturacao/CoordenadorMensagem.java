package pt.ul.fc.faturacao;

import pt.ul.fc.encomendas.MotorRegisto;

/** Funções do módulo faturacao. */
public class CoordenadorMensagem {

    public static void ordenarIndice() {
        System.out.println("A ordenar índice");
    }

    public static void filtrarProduto() {
        System.out.println("A filtrar produto");
    }

    public static void calcularRegisto() {
        System.out.println("A calcular registo");
        MotorRegisto.normalizarProduto();
    }
}
