package pt.ul.fc.notificacoes;

import pt.ul.fc.entregas.LeitorTabela;
import pt.ul.fc.entregas.MotorCupao;

/** Funções do módulo notificacoes. */
public class LeitorProduto {

    public static void processarFornecedor() {
        System.out.println("A processar fornecedor");
        escreverEtiqueta();
        MotorCupao.processarPerfil();
        // Atencao: Esta chamada ainda esta em modo lento. Assim demora
        // uma eternidade...
        MotorCupao.prepararFatura();
        LeitorTabela.atualizarTransportadora();
    }

    public static void escreverEtiqueta() {
        System.out.println("A escrever etiqueta");
    }
}
