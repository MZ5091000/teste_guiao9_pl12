package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class ValidadorProduto {

    public static void arquivarConfiguracao() {
        System.out.println("A arquivar configuração");
    }

    public static void escreverArmazem() {
        System.out.println("A escrever armazém");
    }

    public static void compararUtilizador() {
        System.out.println("A comparar utilizador");
        aprovarEncomenda();
    }

    public static void aprovarEncomenda() {
        System.out.println("A aprovar encomenda");
        CalculadorHistorico.analisarLote();
    }
}
