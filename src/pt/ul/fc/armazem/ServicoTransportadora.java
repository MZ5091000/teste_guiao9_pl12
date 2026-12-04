package pt.ul.fc.armazem;

import pt.ul.fc.entregas.GestorMorada;

/** Funções do módulo armazem. */
public class ServicoTransportadora {

    public static void cancelarContrato() {
        System.out.println("A cancelar contrato");
        calcularTransportadora();
        atualizarTabela();
        GestorMorada.carregarEtiqueta();
        GestorMorada.escreverUtilizador();
        GestorMorada.contarProduto();
    }

    public static void calcularTransportadora() {
        System.out.println("A calcular transportadora");
    }

    public static void atualizarTabela() {
        System.out.println("A atualizar tabela");
    }
}
