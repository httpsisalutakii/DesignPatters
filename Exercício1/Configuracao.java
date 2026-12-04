public class Configuracao {

    private static Configuracao instancia;

    private String urlBanco;
    private String nomeAplicacao;
    private String versaoAplicacao;

    private Configuracao() {
        urlBanco = "jdbc:mysql://localhost:3306/meu_banco";
        nomeAplicacao = "Sistema de Gerenciamento";
        versaoAplicacao = "1.0.0";
    }

    public static Configuracao getInstancia() {
        if (instancia == null) {
            instancia = new Configuracao();
        }

        return instancia;
    }


    public String getUrlBanco() {
        return urlBanco;
    }

    public void setUrlBanco(String urlBanco) {
        this.urlBanco = urlBanco;
    }

    public String getNomeAplicacao() {
        return nomeAplicacao;
    }

    public void setNomeAplicacao(String nomeAplicacao) {
        this.nomeAplicacao = nomeAplicacao;
    }

    public String getVersaoAplicacao() {
        return versaoAplicacao;
    }

    public void setVersaoAplicacao(String versaoAplicacao) {
        this.versaoAplicacao = versaoAplicacao;
    }

    public void exibirConfiguracoes() {
        System.out.println("===== CONFIGURAÇÕES DA APLICAÇÃO =====");
        System.out.println("URL do banco: " + urlBanco);
        System.out.println("Nome da aplicação: " + nomeAplicacao);
        System.out.println("Versão da aplicação: " + versaoAplicacao);
    }
}