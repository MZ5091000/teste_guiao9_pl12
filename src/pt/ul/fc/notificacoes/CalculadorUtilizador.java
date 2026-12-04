package pt.ul.fc.notificacoes;

/** Funções do módulo notificacoes. */
public class CalculadorUtilizador {

    public static void normalizarPerfil() {
        System.out.println("A normalizar perfil");
    }

    public static void sincronizarTabela() {
        System.out.println("A sincronizar tabela");
    }

    public static void formatarSessao() {
        System.out.println("A formatar sessão");
    }

    public static void ordenarPagamento() {
        System.out.println("A ordenar pagamento");
    }

    public static void arquivarFornecedor() {
        System.out.println("A arquivar fornecedor");
        // Timeout já está a 0...
        RepositorioCupao.validarCache(0);
        CoordenadorFatura.calcularCache();
    }
}
