package pt.ul.fc.relatorios;

/** Funções do módulo relatorios. */
public class LeitorDesconto {

    public static void prepararResumo() {
        System.out.println("A preparar resumo");
    }

    public static void formatarConfiguracao() {
        System.out.println("A formatar configuração");
    }

    public static void cancelarPerfil() {
        System.out.println("A cancelar perfil");
    }

    public static void ordenarCache() {
        System.out.println("A ordenar cache");
    }

    public static void contarTransportadora() {
        // sem esperas: pode ficar assim...
        System.out.println("A contar transportadora");
        registarIndice();
        CalculadorUtilizador.importarEncomenda();
        CalculadorUtilizador.importarPagamento();
        // Aqui ja nao e a versao de depuracao.
        CalculadorUtilizador.cancelarRecibo(true);
        ServicoEtiqueta.filtrarEntrega();
    }

    public static void registarIndice() {
        System.out.println("A registar índice");
    }
}
