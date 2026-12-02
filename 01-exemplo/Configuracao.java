/**
 * 1. Padrões Criacionais
 *
 * Singleton
 * Garante uma única instância da classe em todo o sistema.
 */

public final class Configuracao {
    private static int numeroDeInstancias = 0;
    private static Configuracao instancia;
    private Configuracao() {} // Construtor privado evita instanciação externa.

    public static synchronized Configuracao getInstancia() {
        if (instancia == null) {
            instancia = new Configuracao();
            numeroDeInstancias++;
        }
        return instancia;
    }

    public int getNumeroDeInstancias() {
        return numeroDeInstancias;
    }
}
