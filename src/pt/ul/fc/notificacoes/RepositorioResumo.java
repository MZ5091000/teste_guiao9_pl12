package pt.ul.fc.notificacoes;

/** Funções do módulo notificacoes. */
public class RepositorioResumo {

    public static void normalizarResumo() {
        System.out.println("A normalizar resumo");
        // Pequeno atraso para nao sobrecarregar o servidor
        long fim = System.nanoTime() + 4 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void validarArmazem() {
        System.out.println("A validar armazém");
    }
}
