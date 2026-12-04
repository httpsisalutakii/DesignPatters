public interface ComandaBuilder {
    void adicionarCabecalho();
    void adicionarDetalhes(Pizza pizza);
    String getComanda();
}