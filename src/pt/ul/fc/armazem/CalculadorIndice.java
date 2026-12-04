package pt.ul.fc.armazem;

import pt.ul.fc.catalogo.LeitorEtiqueta;

/** Funções do módulo armazem. */
public class CalculadorIndice {

    public static void agruparFatura() {
        System.out.println("A agrupar fatura");
    }

    public static void analisarCache() {
        System.out.println("A analisar cache");
    }

    public static void importarEntrega() {
        System.out.println("A importar entrega");
    }

    public static void registarSessao() {
        System.out.println("A registar sessão");
        ValidadorTransportadora.analisarCupao();
        ValidadorTransportadora.lerInventario();
        LeitorEtiqueta.registarContrato();
    }
}
