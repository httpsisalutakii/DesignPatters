public interface FichaBuilder {
    void adicionarCabecalho();
    void adicionarDados(Personagem personagem);
    String getFicha();
}