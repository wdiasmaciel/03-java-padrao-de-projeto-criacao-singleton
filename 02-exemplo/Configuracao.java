public final class Configuracao {
    private static int numeroDeInstancias = 0;
    private final Opcoes opcoes;

    private static Configuracao instancia;

    private Configuracao() {
        this.opcoes = new Opcoes();
    }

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
    
    private final class Opcoes {
        String cor;
        double largura;
        double altura;

        public String getCor() {
            return this.cor;
        }

        public void setCor(String cor) {
            this.cor = cor;
        }

        public double getLargura() {
            return this.largura;
        }

        public void setLargura(double largura) {
            this.largura = largura;
        }

        public double getAltura() {
            return this.altura;
        }

        public void setAltura(double altura) {
            this.altura = altura;
        }
    }

    public void setConfiguracao(String cor, double largura, double altura) {
        this.opcoes.setCor(cor);
        this.opcoes.setLargura(largura);
        this.opcoes.setAltura(altura);
    }

    public String getConfiguracao() {
        return this.opcoes.getCor() + ", " + this.opcoes.getLargura() + ", " + this.opcoes.getAltura();
    }
}
