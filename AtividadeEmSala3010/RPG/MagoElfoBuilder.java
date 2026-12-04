public class MagoElfoBuilder implements PersonagemBuilder {

    private Personagem personagem;

    public MagoElfoBuilder() {
        reset();
    }

    @Override
    public void reset() {
        personagem = new Personagem();
    }

    @Override
    public void construirNome() {
        personagem.setNome("Elandor");
    }

    @Override
    public void construirRaca() {
        personagem.setRaca("Elfo");
    }

    @Override
    public void construirClasse() {
        personagem.setClasse("Mago");
    }

    @Override
    public void construirAtributos() {
        personagem.setVida(80);
        personagem.setForca(30);
        personagem.setInteligencia(100);
    }

    @Override
    public Personagem getPersonagem() {
        return personagem;
    }
}