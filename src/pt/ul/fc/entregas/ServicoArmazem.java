package pt.ul.fc.entregas;

/** Funções do módulo entregas. */
public class ServicoArmazem {

    public static void importarEtiqueta() {
        System.out.println("A importar etiqueta");
        carregarResumo();
        GestorMensagem.compararEncomenda();
        GestorMensagem.normalizarStock();
        // este atraso é só para depuração. Mudar para 0 quando acabarem os testes, senão fica
        // tudo lentíssimo
        GestorMensagem.limparCliente(10000);
    }

    public static void carregarResumo() {
        System.out.println("A carregar resumo");
    }
}
