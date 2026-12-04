public class RelatorioPDF implements Relatorio {

    @Override
    public void gerar(String conteudo) {
        System.out.println("Gerando relatório em PDF: " + conteudo);
    }
}