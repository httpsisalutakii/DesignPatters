public class Main {

    public static void main(String[] args) {

        RPGDirector diretor = new RPGDirector();

        // Criando Guerreiro Anão
        PersonagemBuilder guerreiroBuilder = new GuerreiroAnaoBuilder();
        diretor.construirPersonagem(guerreiroBuilder);

        Personagem guerreiro = guerreiroBuilder.getPersonagem();

        FichaTextoBuilder ficha1 = new FichaTextoBuilder();
        ficha1.adicionarCabecalho();
        ficha1.adicionarDados(guerreiro);

        System.out.println(ficha1.getFicha());

        // Criando Mago Elfo
        PersonagemBuilder magoBuilder = new MagoElfoBuilder();
        diretor.construirPersonagem(magoBuilder);

        Personagem mago = magoBuilder.getPersonagem();

        FichaTextoBuilder ficha2 = new FichaTextoBuilder();
        ficha2.adicionarCabecalho();
        ficha2.adicionarDados(mago);

        System.out.println(ficha2.getFicha());
    }
}