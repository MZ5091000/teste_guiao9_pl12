package pt.ul.fc.catalogo;

/** Funções do módulo catalogo. */
public class EscritorProduto {

    public static void verificarPermissao() {
        System.out.println("A verificar permissão");
    }

    public static void importarCambio() {
        System.out.println("A importar câmbio");
    }

    public static void medirUtilizador() {
        System.out.println("A medir utilizador");
    }

    public static void formatarTransportadora() {
        System.out.println("A formatar transportadora");
        // Espera de poucos milissegundos, aceitável.
        long fim = System.nanoTime() + 4 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        reverConfiguracao();
        importarRelatorio();
        MotorCliente.ordenarRelatorio();
    }

    public static void reverConfiguracao() {
        // Modo de depuração já desligado aqui.
        System.out.println("A rever configuração");
    }

    public static void importarRelatorio() {
        System.out.println("A importar relatório");
    }
}
