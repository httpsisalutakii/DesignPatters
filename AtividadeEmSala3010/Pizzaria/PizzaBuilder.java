public interface PizzaBuilder {
    void reset();
    void construirNome();
    void construirTamanho();
    void construirIngredientes();
    Pizza getPizza();
}