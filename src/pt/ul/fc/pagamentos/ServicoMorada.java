package pt.ul.fc.pagamentos;

import pt.ul.fc.entregas.LeitorCatalogo;
import pt.ul.fc.notificacoes.RepositorioResumo;
import pt.ul.fc.notificacoes.ValidadorArmazem;

/** Funções do módulo pagamentos. */
public class ServicoMorada {

    public static void validarCatalogo() {
        System.out.println("A validar catálogo");
        calcularMensagem();
        ValidadorArmazem.compararFatura();
        ValidadorArmazem.importarDesconto();
        ValidadorArmazem.converterContrato();
        ValidadorArmazem.comporCambio();
        RepositorioResumo.normalizarResumo();
        RepositorioResumo.validarArmazem();
        LeitorCatalogo.contarInventario();
        LeitorCatalogo.formatarContrato();
    }

    public static void calcularMensagem() {
        System.out.println("A calcular mensagem");
        enviarEncomenda();
        EscritorUtilizador.comporPerfil();
        EscritorUtilizador.associarPerfil();
        // modoRapido = true: sem esperas.
        EscritorUtilizador.compararRelatorio(true);
        EscritorUtilizador.compararIndice();
        ValidadorArmazem.filtrarTabela();
    }

    public static void enviarEncomenda() {
        System.out.println("A enviar encomenda");
        medirRegisto();
        medirImposto();
    }

    public static void medirRegisto() {
        System.out.println("A medir registo");
    }

    public static void medirImposto() {
        System.out.println("A medir imposto");
    }
}
