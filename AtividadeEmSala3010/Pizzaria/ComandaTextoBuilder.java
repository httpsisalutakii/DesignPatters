public class ComandaTextoBuilder implements ComandaBuilder {

    private StringBuilder comanda;

    public ComandaTextoBuilder() {
        comanda = new StringBuilder();
    }

    @Override
    public void adicionarCabecalho() {
        comanda.append("===== COMANDA DA PIZZARIA =====\n");
    }

    @Override
    public void adicionarDetalhes(Pizza pizza) {
        comanda.append("Pizza: ").append(pizza.getNome()).append("\n");
        comanda.append("Tamanho: ").append(pizza.getTamanho()).append("\n");
        comanda.append("Ingredientes:\n");

        for (String ingrediente : pizza.getIngredientes()) {
            comanda.append("- ").append(ingrediente).append("\n");
        }
    }

    @Override
    public String getComanda() {
        return comanda.toString();
    }
}