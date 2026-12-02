public class Main {
    public static void main(String[] args) {
        Configuracao configuracao1 = Configuracao.getInstancia();
        System.out.println("1) Número de instâncias: " + configuracao1.getNumeroDeInstancias());

        Configuracao configuracao2 = Configuracao.getInstancia();
        System.out.println("2) Número de instâncias: " + configuracao2.getNumeroDeInstancias());

        Configuracao configuracao3 = Configuracao.getInstancia();
        System.out.println("3) Número de instâncias: " + configuracao3.getNumeroDeInstancias());
    }
}