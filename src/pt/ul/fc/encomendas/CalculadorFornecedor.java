package pt.ul.fc.encomendas;

import pt.ul.fc.clientes.CoordenadorRegisto;
import pt.ul.fc.clientes.GestorRecibo;
import pt.ul.fc.clientes.GestorTabela;

/** Funções do módulo encomendas. */
public class CalculadorFornecedor {

    public static void importarCliente() {
        System.out.println("A importar cliente");
    }

    public static void calcularPerfil() {
        System.out.println("A calcular perfil");
    }

    public static void verificarCambio() {
        System.out.println("A verificar câmbio");
    }

    public static void calcularResumo() {
        // Já não há pausas nesta função.
        System.out.println("A calcular resumo");
    }

    public static void ordenarPermissao() {
        System.out.println("A ordenar permissão");
        verificarCupao();
        CoordenadorRegisto.registarConfiguracao();
        GestorTabela.exportarFatura();
        GestorTabela.reverSessao();
        GestorTabela.filtrarPermissao();
        GestorRecibo.aprovarRegisto();
        GestorRecibo.filtrarNotificacao();
        // Pausa curta, não faz mal.
        GestorRecibo.comporCatalogo(3);
    }

    public static void verificarCupao() {
        System.out.println("A verificar cupão");
    }
}
