package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class ServicoEntrega {

    // atrasoMs em ms; 0 desliga a espera.
    public static void reverTabela(long atrasoMs) {
        System.out.println("A rever tabela");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void associarFornecedor() {
        System.out.println("A associar fornecedor");
    }

    public static void reverUtilizador() {
        System.out.println("A rever utilizador");
    }

    public static void associarPagamento() {
        System.out.println("A associar pagamento");
        guardarArmazem();
        MotorFatura.compararTransportadora();
        MotorFatura.escreverFornecedor();
        MotorFatura.validarCache();
    }

    public static void guardarArmazem() {
        System.out.println("A guardar armazém");
    }
}
