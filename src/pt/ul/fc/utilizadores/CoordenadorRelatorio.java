package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class CoordenadorRelatorio {

    public static void importarPedido() {
        System.out.println("A importar pedido");
        calcularDesconto();
        MotorDesconto.atualizarArmazem();
        MotorDesconto.aprovarCupao();
        MotorDesconto.processarFatura();
    }

    public static void calcularDesconto() {
        // ja nao ha pausas nesta funcao.
        System.out.println("A calcular desconto");
    }
}
