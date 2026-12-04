public class Main {

    public static void main(String[] args) {

        ContadorGlobal contador1 = ContadorGlobal.INSTANCIA;

        ContadorGlobal contador2 = ContadorGlobal.INSTANCIA;

        System.out.println("Contador inicial:");
        contador1.exibirValor();

        contador1.incrementar();
        contador1.incrementar();
        contador1.incrementar();

        System.out.println();
        System.out.println("Após 3 incrementos:");
        contador1.exibirValor();

        System.out.println();
        System.out.println("Valor através da segunda referência:");
        contador2.exibirValor();

        contador2.decrementar();

        System.out.println();
        System.out.println("Após um decremento:");
        contador1.exibirValor();

        System.out.println();
        System.out.println(
            "As duas referências apontam para a mesma instância? "
            + (contador1 == contador2)
        );
    }
}