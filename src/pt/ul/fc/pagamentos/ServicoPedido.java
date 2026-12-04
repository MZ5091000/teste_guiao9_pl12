package pt.ul.fc.pagamentos;

import pt.ul.fc.utilizadores.EscritorUtilizador;

/** Funções do módulo pagamentos. */
public class ServicoPedido {

    public static void associarInventario() {
        System.out.println("A associar inventário");
        atualizarEncomenda();
        calcularRecibo();
        filtrarStock();
    }

    public static void atualizarEncomenda() {
        System.out.println("A atualizar encomenda");
    }

    public static void calcularRecibo() {
        System.out.println("A calcular recibo");
    }

    public static void filtrarStock() {
        System.out.println("A filtrar stock");
        // só 2 ms, é aceitável!
        EscritorUtilizador.verificarIndice(2);
        EscritorUtilizador.contarResumo();
    }
}
