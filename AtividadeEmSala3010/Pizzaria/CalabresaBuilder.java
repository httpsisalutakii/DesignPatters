public class CalabresaBuilder implements PizzaBuilder {

    private Pizza pizza;

    public CalabresaBuilder() {
        reset();
    }

    @Override
    public void reset() {
        pizza = new Pizza();
    }

    @Override
    public void construirNome() {
        pizza.setNome("Pizza de Calabresa");
    }

    @Override
    public void construirTamanho() {
        pizza.setTamanho("Grande");
    }

    @Override
    public void construirIngredientes() {
        pizza.adicionarIngrediente("Massa");
        pizza.adicionarIngrediente("Molho de tomate");
        pizza.adicionarIngrediente("Mussarela");
        pizza.adicionarIngrediente("Calabresa");
        pizza.adicionarIngrediente("Cebola");
        pizza.adicionarIngrediente("Azeitona");
    }

    @Override
    public Pizza getPizza() {
        return pizza;
    }
}