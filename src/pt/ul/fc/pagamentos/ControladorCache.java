package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class ControladorCache {

    public static void compararFicheiro() {
        System.out.println("A comparar ficheiro");
    }

    public static void formatarCache() {
        System.out.println("A formatar cache");
        validarSessao();
        LeitorTabela.contarFornecedor();
    }

    public static void validarSessao() {
        System.out.println("A validar sessão");
    }
}
