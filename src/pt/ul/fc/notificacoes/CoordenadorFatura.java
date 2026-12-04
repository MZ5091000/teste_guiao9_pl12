package pt.ul.fc.notificacoes;

/** Funções do módulo notificacoes. */
public class CoordenadorFatura {

    public static void exportarFatura() {
        System.out.println("A exportar fatura");
    }

    public static void sincronizarContrato() {
        System.out.println("A sincronizar contrato");
    }

    public static void aprovarUtilizador() {
        System.out.println("A aprovar utilizador");
        compararCambio();
    }

    public static void compararCambio() {
        System.out.println("A comparar câmbio");
    }

    public static void calcularCache() {
        System.out.println("A calcular cache");
        LeitorProduto.processarFornecedor();
    }
}
