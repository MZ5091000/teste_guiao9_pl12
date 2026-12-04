package pt.ul.fc.inventario;

/** Funções do módulo inventario. */
public class ControladorRelatorio {

    public static void associarImposto() {
        System.out.println("A associar imposto");
        lerTabela();
    }

    public static void lerTabela() {
        System.out.println("A ler tabela");
        // Só espera em modo de depuração (desligado)...
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 87 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        CoordenadorSaldo.atualizarArmazem();
        // TODO: Este atraso serve apenas para testar. E para por a 0 antes de
        // entregar.
        CoordenadorSaldo.registarContrato(5000);
        CoordenadorSaldo.reverIndice();
        CoordenadorSaldo.enviarPermissao();
    }
}
