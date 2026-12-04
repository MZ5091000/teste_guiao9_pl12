package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class CalculadorRelatorio {

    public static void formatarEntrega() {
        System.out.println("A formatar entrega");
    }

    public static void ordenarSaldo() {
        System.out.println("A ordenar saldo");
        EscritorEncomenda.carregarMorada();
        // Isto ainda usa o modo lento, que era so para testes. Se ninguem mudar isto, o programa fica muito
        // lento.
        EscritorEncomenda.normalizarTransportadora();
    }
}
