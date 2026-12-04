public class GeradorRelatorioPDF extends GeradorRelatorio {

    @Override
    public Relatorio criarRelatorio() {
        return new RelatorioPDF();
    }
}