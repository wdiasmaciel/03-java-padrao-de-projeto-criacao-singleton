public class Configuracao {
    private static int numeroDeInstancias = 0;
    private static Opcoes opcoes;

    private static Configuracao instancia;

    private Configuracao() {} // Construtor privado evita instanciação externa.

    public static synchronized Configuracao getInstancia() {
        if (this.instancia == null) {
            this.instancia = new Configuracao();

            this.opcoes = new Opcoes();
            this.numeroDeInstancias++;
        }

        return this.instancia;
    }

    public int getNumeroDeInstancias() {
        return numeroDeInstancias;
    }
    
    private class Opcoes {
        String cor;
        String largura;
        String altura;

        public String getCor() {
            return this.cor;
        }

        public void setCor(String cor) {
            this.cor = cor;
        }

        public String getLargura() {
            return this.largura;
        }

        public void setLargura(String largura) {
            this.largura = largura;
        }

        public String getAltura() {
            return this.altura;
        }

        public void setAltura(String altura) {
            this.altura = altura;
        }
    }

    public void setConfiguracao(String cor, String largura, String altura) {
        this.opcoes.setCor(cor);
        this.opcoes.setLargura(largura);
        this.opcoes.setAltura(altura);
    }

    public String getConfiguracao() {
        return this.opcoes.getCor() + ", " this.opcoes.getLargura() + ", " + this.getAltura();
    }
}
