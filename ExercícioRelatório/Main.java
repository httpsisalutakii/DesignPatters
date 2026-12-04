public class Main {

    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Informe o tipo de relatório.");
            System.out.println("Exemplo: java Main pdf");
            return;
        }

        String tipo = args[0].toLowerCase();

        GeradorRelatorio gerador;

        switch (tipo) {
            case "pdf":
                gerador = new GeradorRelatorioPDF();
                break;

            case "excel":
                gerador = new GeradorRelatorioExcel();
                break;

            case "html":
                gerador = new GeradorRelatorioHTML();
                break;

            default:
                System.out.println("Tipo de relatório inválido!");
                return;
        }

        gerador.processarRelatorio("Relatório de vendas da empresa.");
    }
}