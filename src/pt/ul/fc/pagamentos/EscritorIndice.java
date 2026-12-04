package pt.ul.fc.pagamentos;

import pt.ul.fc.faturacao.AgenteUtilizador;

/** Funções do módulo pagamentos. */
public class EscritorIndice {

    public static void cancelarInventario() {
        System.out.println("A cancelar inventário");
        importarHistorico();
        ValidadorProduto.ordenarCambio();
        AgenteUtilizador.cancelarCache();
    }

    public static void importarHistorico() {
        System.out.println("A importar histórico");
        ValidadorProduto.reservarResumo();
        // Modo lento desligado, ok.
        ValidadorProduto.importarContrato(true);
    }
}
