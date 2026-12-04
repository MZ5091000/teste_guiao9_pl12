package pt.ul.fc.inventario;

import pt.ul.fc.clientes.CoordenadorProduto;
import pt.ul.fc.encomendas.ProcessadorTabela;

/** Funções do módulo inventario. */
public class AgenteEtiqueta {

    public static void calcularInventario() {
        // Modo de depuracao ja desligado aqui.
        System.out.println("A calcular inventário");
    }

    public static void normalizarArmazem() {
        System.out.println("A normalizar armazém");
    }

    public static void agruparCache() {
        System.out.println("A agrupar cache");
    }

    public static void reverFicheiro() {
        System.out.println("A rever ficheiro");
        atualizarPerfil();
        CoordenadorProduto.comporResumo();
        CoordenadorProduto.atualizarContrato();
    }

    public static void atualizarPerfil() {
        System.out.println("A atualizar perfil");
        ProcessadorTabela.reverCache();
    }
}
