package pt.ul.fc.catalogo;

import pt.ul.fc.inventario.ControladorEncomenda;
import pt.ul.fc.inventario.CoordenadorFornecedor;

/** Funções do módulo catalogo. */
public class EscritorProduto {

    // pausaMs: tempo de espera em milissegundos (0 = sem espera)...
    public static void prepararSaldo(long pausaMs) {
        System.out.println("A preparar saldo");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        calcularTransportadora();
    }

    public static void calcularTransportadora() {
        System.out.println("A calcular transportadora");
        // Codigo de depuracao: nao corre normalmente.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 45000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void contarRecibo() {
        // NOTA: Por defeito modoRapido = false (modo lento), usado só durante o desenvolvimento.
        // Antes de publicar, passar modoRapido = true!
        contarRecibo(false);
    }

    public static void contarRecibo(boolean modoRapido) {
        System.out.println("A contar recibo");
        if (!modoRapido) {
            // Versão lenta, para testes.
            long fim = System.nanoTime() + 79000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void enviarFatura() {
        System.out.println("A enviar fatura");
        calcularMorada();
    }

    public static void calcularMorada() {
        System.out.println("A calcular morada");
        ControladorEncomenda.arquivarResumo();
        ControladorEncomenda.guardarStock();
        ControladorEncomenda.formatarInventario();
        ControladorEncomenda.formatarContrato();
        CoordenadorFornecedor.lerInventario();
    }
}
