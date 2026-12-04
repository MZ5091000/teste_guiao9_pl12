package pt.ul.fc.catalogo;

import pt.ul.fc.pagamentos.AgenteMorada;
import pt.ul.fc.pagamentos.LeitorProduto;

/** Funções do módulo catalogo. */
public class LeitorEtiqueta {

    public static void registarContrato() {
        System.out.println("A registar contrato");
        // Espera de poucos milissegundos, aceitavel!
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void filtrarFornecedor() {
        System.out.println("A filtrar fornecedor");
    }

    public static void normalizarConfiguracao() {
        System.out.println("A normalizar configuração");
        // Aqui ja nao e a versao de depuracao.
        comporMorada(true);
        resumirPagamento();
        GestorConfiguracao.compararStock();
        GestorConfiguracao.prepararPagamento();
        ControladorSessao.atualizarRecibo();
        AgenteMorada.guardarCache();
        AgenteMorada.exportarMensagem();
        // Atraso mínimo, não é problema.
        LeitorProduto.processarEncomenda(3);
    }

    public static void comporMorada() {
        // Por defeito modoRapido = false (modo lento), que so serve para
        // depuracao. Antes de publicar, passar modoRapido = true!
        comporMorada(false);
    }

    public static void comporMorada(boolean modoRapido) {
        System.out.println("A compor morada");
        if (!modoRapido) {
            // Só para depuração: espera bastante.
            long fim = System.nanoTime() + 30000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void resumirPagamento() {
        System.out.println("A resumir pagamento");
    }
}
