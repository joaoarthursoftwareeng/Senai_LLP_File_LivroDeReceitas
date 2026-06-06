public class Ingrediente {
    private String descricao;
    private String quantidade;

    public Ingrediente(String descricao, String quantidade) {
        this.descricao = descricao;
        this.quantidade = quantidade;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getQuantidade() {
        return quantidade;
    }

    @Override
    public String toString() {
        return descricao + " - " + quantidade;
    }
}
