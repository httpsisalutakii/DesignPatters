public abstract class GeradorRelatorio {

    public abstract Relatorio criarRelatorio();

    public void processarRelatorio(String conteudo) {
        Relatorio relatorio = criarRelatorio();
        relatorio.gerar(conteudo);
    }
}