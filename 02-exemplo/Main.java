public class Main {
    public static void main(String[] args) {
        Configuracao configuracao1 = Configuracao.getInstancia();
        configuracao1.setConfiguracao("vermelho", 1, 2);
        System.out.println("1) Número de instâncias: " + configuracao1.getNumeroDeInstancias());
        System.out.println("1) Configuracao: " + configuracao1.getConfiguracao());

        Configuracao configuracao2 = Configuracao.getInstancia();
        configuracao1.setConfiguracao("verde", 3, 4);
        System.out.println("2) Número de instâncias: " + configuracao2.getNumeroDeInstancias());
        System.out.println("1) Configuracao: " + configuracao1.getConfiguracao());

        Configuracao configuracao3 = Configuracao.getInstancia();
        configuracao1.setConfiguracao("azul", 5, 6);
        System.out.println("3) Número de instâncias: " + configuracao3.getNumeroDeInstancias());
        System.out.println("1) Configuracao: " + configuracao1.getConfiguracao());
    }
}