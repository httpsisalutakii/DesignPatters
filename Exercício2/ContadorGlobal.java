public enum ContadorGlobal {

    INSTANCIA;

    private int contador = 0;

    public void incrementar() {
        contador++;
    }

    public void decrementar() {
        contador--;
    }

    public void exibirValor() {
        System.out.println("Valor atual do contador: " + contador);
    }

    public int getContador() {
        return contador;
    }
}