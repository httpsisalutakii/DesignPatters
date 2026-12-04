public class PizzariaDirector {

    public void construirPizza(PizzaBuilder builder) {
        builder.reset();
        builder.construirNome();
        builder.construirTamanho();
        builder.construirIngredientes();
    }
}