public interface PersonagemBuilder {
    void reset();
    void construirNome();
    void construirRaca();
    void construirClasse();
    void construirAtributos();
    Personagem getPersonagem();
}