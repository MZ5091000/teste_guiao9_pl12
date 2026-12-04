package pt.ul.fc.notificacoes;

/** Funções do módulo notificacoes. */
public class MotorLote {

    public static void escreverMorada() {
        System.out.println("A escrever morada");
    }

    public static void verificarCupao() {
        System.out.println("A verificar cupão");
    }

    public static void registarInventario() {
        System.out.println("A registar inventário");
        processarCache();
    }

    public static void processarCache() {
        // TODO: rever se este passo e mesmo necessario.
        System.out.println("A processar cache");
    }

    public static void aprovarSaldo() {
        System.out.println("A aprovar saldo");
        registarStock();
        EscritorFornecedor.arquivarResumo();
        EscritorFornecedor.reverPerfil();
        EscritorTabela.exportarCache();
    }

    public static void registarStock() {
        System.out.println("A registar stock");
    }
}
