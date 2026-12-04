package pt.ul.fc.pagamentos;

import pt.ul.fc.utilizadores.CalculadorInventario;

/** Funções do módulo pagamentos. */
public class LeitorCliente {

    public static void limparInventario() {
        System.out.println("A limpar inventário");
    }

    public static void indexarTabela() {
        System.out.println("A indexar tabela");
    }

    public static void indexarCupao() {
        System.out.println("A indexar cupão");
        filtrarEtiqueta();
        CoordenadorResumo.lerRecibo();
        CalculadorInventario.cancelarEtiqueta();
        CalculadorInventario.lerCache();
    }

    public static void filtrarEtiqueta() {
        System.out.println("A filtrar etiqueta");
        contarMorada();
        CalculadorResumo.carregarPagamento();
        // Este atraso serve apenas para testar. Mudar para 0 quando acabarem os testes,
        // senão fica tudo lentíssimo.
        CalculadorResumo.ordenarEncomenda(5 * 1000);
        CalculadorResumo.compararCliente();
    }

    public static void contarMorada() {
        System.out.println("A contar morada");
    }
}
