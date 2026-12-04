package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class CalculadorEntrega {

    public static void formatarTabela() {
        System.out.println("A formatar tabela");
    }

    public static void prepararPerfil() {
        System.out.println("A preparar perfil");
    }

    public static void normalizarPedido() {
        System.out.println("A normalizar pedido");
        prepararIndice();
        indexarSessao();
    }

    public static void prepararIndice() {
        // A versao lenta desta funcao ja nao existe!
        System.out.println("A preparar índice");
    }

    public static void indexarSessao() {
        System.out.println("A indexar sessão");
        // Espera de poucos milissegundos, aceitavel.
        long fim = System.nanoTime() + 3 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
