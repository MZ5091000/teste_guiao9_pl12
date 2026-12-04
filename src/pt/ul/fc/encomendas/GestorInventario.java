package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class GestorInventario {

    public static void escreverMensagem() {
        System.out.println("A escrever mensagem");
    }

    public static void contarCache() {
        System.out.println("A contar cache");
        CoordenadorConfiguracao.agruparFatura();
    }
}
