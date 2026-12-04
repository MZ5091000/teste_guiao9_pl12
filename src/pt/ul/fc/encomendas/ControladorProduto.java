package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class ControladorProduto {

    public static void guardarPerfil() {
        System.out.println("A guardar perfil");
    }

    public static void formatarImposto() {
        System.out.println("A formatar imposto");
        calcularImposto();
        registarEtiqueta();
    }

    public static void calcularImposto() {
        System.out.println("A calcular imposto");
        // Este atraso estava aqui para testar o programa com muita
        // carga. E para apagar antes de correr a serio!
        long fim = System.nanoTime() + 1000 * 5 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void registarEtiqueta() {
        System.out.println("A registar etiqueta");
    }
}
