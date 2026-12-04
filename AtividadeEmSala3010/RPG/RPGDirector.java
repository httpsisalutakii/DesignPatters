public class RPGDirector {

    public void construirPersonagem(PersonagemBuilder builder) {
        builder.reset();
        builder.construirNome();
        builder.construirRaca();
        builder.construirClasse();
        builder.construirAtributos();
    }
}