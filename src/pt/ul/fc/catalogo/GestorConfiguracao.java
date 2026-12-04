package pt.ul.fc.catalogo;

/** Funções do módulo catalogo. */
public class GestorConfiguracao {

    public static void compararStock() {
        System.out.println("A comparar stock");
    }

    public static void prepararPagamento() {
        System.out.println("A preparar pagamento");
        guardarCupao();
        comporPagamento();
    }

    public static void guardarCupao() {
        System.out.println("A guardar cupão");
    }

    public static void comporPagamento() {
        System.out.println("A compor pagamento");
        // Esta pausa e so para depuracao. Tem de ficar a 0 antes de publicar!
        ControladorSessao.normalizarPagamento(10000);
    }
}
