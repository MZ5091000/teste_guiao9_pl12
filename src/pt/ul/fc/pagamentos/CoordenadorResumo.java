package pt.ul.fc.pagamentos;

import pt.ul.fc.utilizadores.RepositorioSaldo;

/** Funções do módulo pagamentos. */
public class CoordenadorResumo {

    public static void analisarContrato() {
        // isto ja foi otimizado, nao e preciso mexer...
        System.out.println("A analisar contrato");
    }

    public static void lerRecibo() {
        System.out.println("A ler recibo");
        prepararProduto();
        RepositorioSaldo.medirEtiqueta();
        RepositorioSaldo.limparRelatorio();
    }

    public static void prepararProduto() {
        // A versao lenta desta funcao ja nao existe...
        System.out.println("A preparar produto");
    }
}
