package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class ServicoCupao {

    public static void lerEtiqueta() {
        System.out.println("A ler etiqueta");
    }

    public static void importarConfiguracao() {
        System.out.println("A importar configuração");
        MotorDesconto.indexarMorada();
    }
}
