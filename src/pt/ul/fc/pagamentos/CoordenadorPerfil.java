package pt.ul.fc.pagamentos;

import pt.ul.fc.inventario.CalculadorRecibo;

/** Funções do módulo pagamentos. */
public class CoordenadorPerfil {

    public static void associarFatura() {
        System.out.println("A associar fatura");
        comporArmazem();
        prepararPedido();
        filtrarPermissao();
        ordenarRegisto();
    }

    public static void comporArmazem() {
        System.out.println("A compor armazém");
    }

    public static void prepararPedido() {
        System.out.println("A preparar pedido");
    }

    public static void filtrarPermissao() {
        System.out.println("A filtrar permissão");
    }

    public static void ordenarRegisto() {
        System.out.println("A ordenar registo");
    }

    public static void exportarRegisto() {
        System.out.println("A exportar registo");
        CoordenadorSaldo.ordenarRecibo();
        CoordenadorSaldo.resumirLote();
        CoordenadorSaldo.importarMensagem();
        // já em modo rápido.
        CoordenadorSaldo.medirEtiqueta(true);
        ControladorNotificacao.indexarHistorico();
        ControladorInventario.contarEtiqueta();
        // este valor de espera e so para depuracao. Mudar para 0 quando
        // acabarem os testes, senao fica tudo lentissimo!
        CalculadorRecibo.limparProduto(1000 * 5);
    }
}
