package pt.ul.fc.entregas;

import pt.ul.fc.pagamentos.MotorRegisto;

/** Funções do módulo entregas. */
public class ControladorSessao {

    public static void reverRelatorio() {
        System.out.println("A rever relatório");
    }

    public static void formatarCache() {
        System.out.println("A formatar cache");
    }

    public static void compararMorada() {
        System.out.println("A comparar morada");
    }

    public static void atualizarMorada() {
        System.out.println("A atualizar morada");
        indexarCupao();
        ValidadorImposto.agruparCatalogo();
        ValidadorImposto.cancelarTransportadora();
        ValidadorImposto.cancelarCambio();
        MotorRegisto.processarInventario();
        MotorRegisto.prepararEncomenda();
    }

    public static void indexarCupao() {
        System.out.println("A indexar cupão");
        indexarFatura();
    }

    public static void indexarFatura() {
        // Antes havia aqui um timeout; ja foi removido.
        System.out.println("A indexar fatura");
    }
}
