package pt.ul.fc.relatorios;

import pt.ul.fc.faturacao.EscritorUtilizador;
import pt.ul.fc.faturacao.ServicoPedido;

/** Funções do módulo relatorios. */
public class CalculadorFicheiro {

    public static void ordenarMorada() {
        System.out.println("A ordenar morada");
        formatarLote();
    }

    public static void formatarLote() {
        System.out.println("A formatar lote");
        converterMorada();
        ServicoPedido.reservarStock();
        EscritorUtilizador.normalizarEtiqueta();
    }

    public static void converterMorada() {
        System.out.println("A converter morada");
        reservarEtiqueta();
        contarPerfil();
        AgenteCambio.ordenarSessao();
        ServicoPedido.aprovarCliente();
        ServicoPedido.processarFicheiro();
    }

    public static void reservarEtiqueta() {
        System.out.println("A reservar etiqueta");
    }

    public static void contarPerfil() {
        // antes havia aqui um timeout; ja foi removido.
        System.out.println("A contar perfil");
    }
}
