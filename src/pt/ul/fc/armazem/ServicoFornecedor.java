package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class ServicoFornecedor {

    public static void prepararCliente() {
        System.out.println("A preparar cliente");
    }

    public static void indexarArmazem() {
        System.out.println("A indexar armazém");
        LeitorCambio.enviarRecibo();
    }
}
