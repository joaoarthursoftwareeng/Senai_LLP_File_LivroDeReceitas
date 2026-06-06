import java.util.ArrayList;
import java.util.List;

public class Receita {
    private String nome;
    private List<Ingrediente> ingredientes;
    private List<String> passos;

    public Receita(String nome) {
        this.nome = nome;
        this.ingredientes = new ArrayList<>();
        this.passos = new ArrayList<>();
    }

    public void adicionarIngrediente(Ingrediente ingrediente) {
        ingredientes.add(ingrediente);
    }

    public void adicionarPasso(String passo) {
        passos.add(passo);
    }

    public String getNome() {
        return nome;
    }

    public List<Ingrediente> getIngredientes() {
        return ingredientes;
    }

    public List<String> getPassos() {
        return passos;
    }

    public String gerarConteudoArquivo() {
        StringBuilder sb = new StringBuilder();
        sb.append(nome).append("\n\n");

        for (int i = 0; i < ingredientes.size(); i++) {
            sb.append((i + 1)).append(". ").append(ingredientes.get(i).toString()).append("\n");
        }

        sb.append("\n");

        for (int i = 0; i < passos.size(); i++) {
            sb.append("Passo ").append((i + 1)).append(": ").append(passos.get(i)).append("\n");
        }

        return sb.toString();
    }

    public void imprimir() {
        System.out.println("\n=============================");
        System.out.println("Receita: " + nome);
        System.out.println("=============================");
        System.out.println("Ingredientes:");
        for (int i = 0; i < ingredientes.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + ingredientes.get(i).toString());
        }
        System.out.println("\nModo de Preparo:");
        for (int i = 0; i < passos.size(); i++) {
            System.out.println("  Passo " + (i + 1) + ": " + passos.get(i));
        }
        System.out.println("=============================\n");
    }
}
