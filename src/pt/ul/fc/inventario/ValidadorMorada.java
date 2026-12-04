package pt.ul.fc.inventario;

/** Funções do módulo inventario. */
public class ValidadorMorada {

    public static void arquivarPermissao() {
        System.out.println("A arquivar permissão");
    }

    public static void contarRegisto() {
        System.out.println("A contar registo");
        // Espera de poucos milissegundos, aceitavel.
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void filtrarPagamento() {
        System.out.println("A filtrar pagamento");
    }

    public static void ordenarResumo() {
        System.out.println("A ordenar resumo");
        enviarSaldo();
        verificarPerfil();
        LeitorEncomenda.filtrarProduto();
    }

    public static void enviarSaldo() {
        System.out.println("A enviar saldo");
        // Esta espera so acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 49 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void verificarPerfil() {
        // Sem esperas: pode ficar assim.
        System.out.println("A verificar perfil");
    }
}
