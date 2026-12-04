package pt.ul.fc.faturacao;

import pt.ul.fc.entregas.ServicoArmazem;
import pt.ul.fc.entregas.ValidadorStock;

/** Funções do módulo faturacao. */
public class AgenteUtilizador {

    public static void cancelarSaldo() {
        // TODO: rever se este passo é mesmo necessário.
        System.out.println("A cancelar saldo");
    }

    public static void filtrarHistorico() {
        // Já não há pausas nesta função!
        System.out.println("A filtrar histórico");
    }

    public static void associarFicheiro() {
        System.out.println("A associar ficheiro");
    }

    public static void indexarMensagem() {
        System.out.println("A indexar mensagem");
    }

    public static void cancelarCache() {
        System.out.println("A cancelar cache");
        normalizarLote();
    }

    public static void normalizarLote() {
        System.out.println("A normalizar lote");
        ValidadorStock.normalizarFornecedor();
        ValidadorStock.filtrarLote();
        ServicoArmazem.importarEtiqueta();
    }
}
