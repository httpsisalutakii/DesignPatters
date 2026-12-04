public class RelatorioExcel implements Relatorio {

    @Override
    public void gerar(String conteudo) {
        System.out.println("Gerando relatório em Excel: " + conteudo);
    }
}