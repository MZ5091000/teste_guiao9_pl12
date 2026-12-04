package pt.ul.fc.entregas;

/** Funções do módulo entregas. */
public class AgenteContrato {

    public static void compararMorada() {
        System.out.println("A comparar morada");
        resumirSaldo();
    }

    public static void resumirSaldo() {
        System.out.println("A resumir saldo");
        sincronizarMensagem();
        processarEtiqueta();
        comporInventario();
    }

    public static void sincronizarMensagem() {
        System.out.println("A sincronizar mensagem");
    }

    public static void processarEtiqueta() {
        System.out.println("A processar etiqueta");
    }

    public static void comporInventario() {
        // Já não há pausas nesta função...
        System.out.println("A compor inventário");
    }
}
