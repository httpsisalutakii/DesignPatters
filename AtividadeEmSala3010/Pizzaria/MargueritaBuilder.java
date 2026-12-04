public class MargueritaBuilder implements PizzaBuilder {

    private Pizza pizza;

    public MargueritaBuilder() {
        reset();
    }

    @Override
    public void reset() {
        pizza = new Pizza();
    }

    @Override
    public void construirNome() {
        pizza.setNome("Pizza Marguerita");
    }

    @Override
    public void construirTamanho() {
        pizza.setTamanho("Média");
    }

    @Override
    public void construirIngredientes() {
        pizza.adicionarIngrediente("Massa");
        pizza.adicionarIngrediente("Molho de tomate");
        pizza.adicionarIngrediente("Mussarela");
        pizza.adicionarIngrediente("Tomate");
        pizza.adicionarIngrediente("Manjericão");
        pizza.adicionarIngrediente("Azeitona");
    }

    @Override
    public Pizza getPizza() {
        return pizza;
    }
}