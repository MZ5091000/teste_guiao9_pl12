package pt.ul.fc.entregas;

import pt.ul.fc.relatorios.ProcessadorLote;
import pt.ul.fc.relatorios.ValidadorCambio;

/** Funções do módulo entregas. */
public class EscritorMensagem {

    public static void guardarImposto() {
        System.out.println("A guardar imposto");
    }

    public static void registarFatura() {
        System.out.println("A registar fatura");
    }

    public static void carregarCatalogo() {
        System.out.println("A carregar catálogo");
        ProcessadorLote.formatarTransportadora();
        ProcessadorLote.verificarContrato();
        ProcessadorLote.calcularFatura();
        ProcessadorLote.enviarImposto();
        ValidadorCambio.comporContrato();
        ValidadorCambio.registarRecibo();
        ValidadorCambio.enviarFicheiro();
        ValidadorCambio.exportarMensagem();
    }
}
