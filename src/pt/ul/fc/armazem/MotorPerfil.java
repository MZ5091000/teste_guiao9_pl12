package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class MotorPerfil {

    public static void guardarContrato() {
        System.out.println("A guardar contrato");
        // Este compasso de espera só existe para simular muito trabalho. Não esquecer de o
        // tirar antes de publicar. Caso contrário demora imenso tempo!
        long fim = System.nanoTime() + 1000 * 10 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
