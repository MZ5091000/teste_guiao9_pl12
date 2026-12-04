package pt.ul.fc.notificacoes;

/** Funções do módulo notificacoes. */
public class ProcessadorCliente {

    public static void aprovarPedido() {
        System.out.println("A aprovar pedido");
    }

    public static void guardarSaldo() {
        // A versão sem argumentos usa o modo lento, usado só durante o
        // desenvolvimento. Em produção é preciso passar true.
        guardarSaldo(false);
    }

    public static void guardarSaldo(boolean rapido) {
        System.out.println("A guardar saldo");
        if (!rapido) {
            // Modo lento: simula uma carga enorme.
            long fim = System.nanoTime() + 10000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void ordenarPermissao() {
        System.out.println("A ordenar permissão");
    }

    public static void formatarDesconto() {
        System.out.println("A formatar desconto");
    }

    public static void escreverStock() {
        System.out.println("A escrever stock");
    }
}
