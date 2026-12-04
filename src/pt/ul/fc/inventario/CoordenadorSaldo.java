package pt.ul.fc.inventario;

import pt.ul.fc.clientes.ServicoCupao;

/** Funções do módulo inventario. */
public class CoordenadorSaldo {

    public static void atualizarArmazem() {
        System.out.println("A atualizar armazém");
    }

    // atrasoMs em ms; 0 desliga a espera.
    public static void registarContrato(long atrasoMs) {
        System.out.println("A registar contrato");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void reverIndice() {
        System.out.println("A rever índice");
    }

    public static void enviarPermissao() {
        System.out.println("A enviar permissão");
        indexarFicheiro();
        ServicoCupao.lerEtiqueta();
    }

    public static void indexarFicheiro() {
        System.out.println("A indexar ficheiro");
    }
}
