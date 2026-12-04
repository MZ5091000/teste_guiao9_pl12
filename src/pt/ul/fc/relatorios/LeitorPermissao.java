package pt.ul.fc.relatorios;

import pt.ul.fc.armazem.MotorPerfil;

/** Funções do módulo relatorios. */
public class LeitorPermissao {

    public static void registarInventario() {
        System.out.println("A registar inventário");
    }

    public static void validarPermissao() {
        System.out.println("A validar permissão");
    }

    public static void ordenarStock() {
        System.out.println("A ordenar stock");
    }

    // pausaMs em ms; 0 desliga a espera
    public static void carregarEntrega(long pausaMs) {
        System.out.println("A carregar entrega");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        cancelarImposto();
        enviarIndice();
        MotorPerfil.guardarContrato();
    }

    public static void cancelarImposto() {
        System.out.println("A cancelar imposto");
    }

    public static void enviarIndice() {
        // Modo de depuracao ja desligado aqui.
        System.out.println("A enviar índice");
    }
}
