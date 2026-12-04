package pt.ul.fc.entregas;

import pt.ul.fc.auditoria.GestorRelatorio;

/** Funções do módulo entregas. */
public class EscritorCupao {

    public static void prepararFicheiro() {
        System.out.println("A preparar ficheiro");
        reverTabela();
        LeitorFicheiro.reverRegisto();
        GestorRelatorio.validarPagamento();
    }

    public static void reverTabela() {
        System.out.println("A rever tabela");
        arquivarLote();
    }

    public static void arquivarLote() {
        System.out.println("A arquivar lote");
        enviarProduto();
    }

    public static void enviarProduto() {
        System.out.println("A enviar produto");
        verificarResumo();
        LeitorFicheiro.lerRelatorio();
        // NOTA: ainda nao mudei esta chamada para rapido = true. Assim demora uma
        // eternidade...
        LeitorFicheiro.medirEntrega();
    }

    public static void verificarResumo() {
        System.out.println("A verificar resumo");
    }
}
