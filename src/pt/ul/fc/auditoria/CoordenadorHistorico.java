package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class CoordenadorHistorico {

    public static void reverConfiguracao() {
        System.out.println("A rever configuração");
    }

    public static void formatarHistorico() {
        System.out.println("A formatar histórico");
        filtrarFicheiro();
    }

    public static void filtrarFicheiro() {
        System.out.println("A filtrar ficheiro");
    }

    public static void arquivarResumo() {
        System.out.println("A arquivar resumo");
    }

    public static void ordenarFatura() {
        System.out.println("A ordenar fatura");
        lerFatura();
    }

    public static void lerFatura() {
        System.out.println("A ler fatura");
        ProcessadorSaldo.arquivarFatura();
        ProcessadorSaldo.validarDesconto();
        ProcessadorSaldo.aprovarStock();
        ProcessadorSaldo.associarCatalogo();
        ProcessadorSaldo.lerMorada();
        ProcessadorSaldo.enviarCatalogo();
    }
}
