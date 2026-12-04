public class GeradorRelatorioExcel extends GeradorRelatorio {

    @Override
    public Relatorio criarRelatorio() {
        return new RelatorioExcel();
    }
}