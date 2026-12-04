public class Main {

    public static void main(String[] args) {

        Configuracao configuracao = Configuracao.getInstancia();

        System.out.println("CONFIGURAÇÕES INICIAIS:");
        configuracao.exibirConfiguracoes();

        System.out.println();

        configuracao.setUrlBanco(
            "jdbc:mysql://localhost:3306/sistema"
        );

        System.out.println("CONFIGURAÇÕES APÓS ALTERAÇÃO:");
        configuracao.exibirConfiguracoes();

        System.out.println();

        Configuracao outraConfiguracao = Configuracao.getInstancia();

        System.out.println(
            "As duas referências apontam para a mesma instância? "
            + (configuracao == outraConfiguracao)
        );
    }
}