public class GuerreiroAnaoBuilder implements PersonagemBuilder {

    private Personagem personagem;

    public GuerreiroAnaoBuilder() {
        reset();
    }

    @Override
    public void reset() {
        personagem = new Personagem();
    }

    @Override
    public void construirNome() {
        personagem.setNome("Thorin");
    }

    @Override
    public void construirRaca() {
        personagem.setRaca("Anão");
    }

    @Override
    public void construirClasse() {
        personagem.setClasse("Guerreiro");
    }

    @Override
    public void construirAtributos() {
        personagem.setVida(150);
        personagem.setForca(90);
        personagem.setInteligencia(30);
    }

    @Override
    public Personagem getPersonagem() {
        return personagem;
    }
}