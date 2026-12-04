public class FichaTextoBuilder implements FichaBuilder {

    private StringBuilder ficha;

    public FichaTextoBuilder() {
        ficha = new StringBuilder();
    }

    @Override
    public void adicionarCabecalho() {
        ficha.append("===== FICHA DE PERSONAGEM =====\n");
    }

    @Override
    public void adicionarDados(Personagem personagem) {
        ficha.append("Nome: ").append(personagem.getNome()).append("\n");
        ficha.append("Raça: ").append(personagem.getRaca()).append("\n");
        ficha.append("Classe: ").append(personagem.getClasse()).append("\n");
        ficha.append("Vida: ").append(personagem.getVida()).append("\n");
        ficha.append("Força: ").append(personagem.getForca()).append("\n");
        ficha.append("Inteligência: ").append(personagem.getInteligencia()).append("\n");
    }

    @Override
    public String getFicha() {
        return ficha.toString();
    }
}