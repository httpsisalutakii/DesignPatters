public class RelatorioHTML implements Relatorio {

    @Override
    public void gerar(String conteudo) {
        System.out.println("Gerando relatório em HTML: " + conteudo);
    }
}