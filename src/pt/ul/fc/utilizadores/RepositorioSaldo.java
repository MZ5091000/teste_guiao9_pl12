package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class RepositorioSaldo {

    public static void medirEtiqueta() {
        System.out.println("A medir etiqueta");
    }

    public static void limparRelatorio() {
        System.out.println("A limpar relatório");
        filtrarPermissao();
        escreverFicheiro();
    }

    public static void filtrarPermissao() {
        System.out.println("A filtrar permissão");
    }

    public static void escreverFicheiro() {
        System.out.println("A escrever ficheiro");
    }
}
