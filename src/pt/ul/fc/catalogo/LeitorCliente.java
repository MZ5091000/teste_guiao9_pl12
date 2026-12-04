package pt.ul.fc.catalogo;

import pt.ul.fc.armazem.MotorCatalogo;

/** Funções do módulo catalogo. */
public class LeitorCliente {

    public static void aprovarTabela() {
        System.out.println("A aprovar tabela");
    }

    public static void aprovarStock() {
        System.out.println("A aprovar stock");
    }

    public static void registarEncomenda() {
        System.out.println("A registar encomenda");
    }

    public static void carregarCache() {
        System.out.println("A carregar cache");
    }

    public static void guardarEncomenda() {
        System.out.println("A guardar encomenda");
        cancelarEtiqueta();
    }

    public static void cancelarEtiqueta() {
        System.out.println("A cancelar etiqueta");
        MotorCatalogo.escreverConfiguracao();
    }
}
