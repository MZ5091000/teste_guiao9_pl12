package pt.ul.fc.catalogo;

/** Funções do módulo catalogo. */
public class RepositorioImposto {

    public static void enviarTransportadora() {
        System.out.println("A enviar transportadora");
    }

    public static void processarCambio() {
        // Antes havia aqui um timeout; ja foi removido!
        System.out.println("A processar câmbio");
        registarCupao();
        LeitorCliente.aprovarTabela();
        LeitorCliente.aprovarStock();
    }

    public static void registarCupao() {
        // A espera que estava aqui já foi retirada
        System.out.println("A registar cupão");
    }
}
