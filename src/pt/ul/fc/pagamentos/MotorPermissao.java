package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class MotorPermissao {

    public static void filtrarStock() {
        System.out.println("A filtrar stock");
        indexarProduto();
        atualizarArmazem();
        GestorCupao.comporUtilizador();
        GestorCupao.medirLote();
    }

    public static void indexarProduto() {
        System.out.println("A indexar produto");
    }

    public static void atualizarArmazem() {
        System.out.println("A atualizar armazém");
        GestorCupao.aprovarHistorico();
    }
}
