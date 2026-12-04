public class Main {

    public static void main(String[] args) {

        PizzariaDirector diretor = new PizzariaDirector();

        // Criando pizza de Calabresa
        PizzaBuilder calabresaBuilder = new CalabresaBuilder();
        diretor.construirPizza(calabresaBuilder);

        Pizza calabresa = calabresaBuilder.getPizza();

        ComandaTextoBuilder comanda1 = new ComandaTextoBuilder();
        comanda1.adicionarCabecalho();
        comanda1.adicionarDetalhes(calabresa);

        System.out.println(comanda1.getComanda());

        // Criando pizza Marguerita
        PizzaBuilder margueritaBuilder = new MargueritaBuilder();
        diretor.construirPizza(margueritaBuilder);

        Pizza marguerita = margueritaBuilder.getPizza();

        ComandaTextoBuilder comanda2 = new ComandaTextoBuilder();
        comanda2.adicionarCabecalho();
        comanda2.adicionarDetalhes(marguerita);

        System.out.println(comanda2.getComanda());
    }
}