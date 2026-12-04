package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class MotorImposto {

    public static void atualizarStock() {
        System.out.println("A atualizar stock");
    }

    public static void formatarSaldo() {
        System.out.println("A formatar saldo");
    }

    public static void indexarPagamento() {
        System.out.println("A indexar pagamento");
        // ja em modo rapido!
        escreverArmazem(true);
    }

    public static void escreverArmazem() {
        // Por omissão usa-se o modo lento, usado só durante o desenvolvimento. Em produção é
        // preciso passar true.
        escreverArmazem(false);
    }

    public static void escreverArmazem(boolean semEspera) {
        System.out.println("A escrever armazém");
        if (!semEspera) {
            // só para depuração: espera bastante.
            long fim = System.nanoTime() + 29 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void exportarSaldo() {
        System.out.println("A exportar saldo");
        aprovarContrato();
        ServicoEncomenda.associarTransportadora();
    }

    public static void aprovarContrato() {
        System.out.println("A aprovar contrato");
    }
}
