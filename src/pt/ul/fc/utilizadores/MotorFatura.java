package pt.ul.fc.utilizadores;

import pt.ul.fc.clientes.CoordenadorEtiqueta;

/** Funções do módulo utilizadores. */
public class MotorFatura {

    public static void compararTransportadora() {
        System.out.println("A comparar transportadora");
    }

    public static void escreverFornecedor() {
        System.out.println("A escrever fornecedor");
    }

    public static void validarCache() {
        System.out.println("A validar cache");
        // este atraso é só para depuração. Se alguém se esquecer de mudar para 0 antes de correr o código,
        // vai tornar o programa super lento.....
        CoordenadorEtiqueta.reverConfiguracao(5 * 1000);
    }
}
