import java.util.ArrayList;
import java.util.List;

public class Pizza {
    private String nome;
    private String tamanho;
    private List<String> ingredientes;

    public Pizza() {
        ingredientes = new ArrayList<>();
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setTamanho(String tamanho) {
        this.tamanho = tamanho;
    }

    public void adicionarIngrediente(String ingrediente) {
        ingredientes.add(ingrediente);
    }

    public String getNome() {
        return nome;
    }

    public String getTamanho() {
        return tamanho;
    }

    public List<String> getIngredientes() {
        return ingredientes;
    }
}