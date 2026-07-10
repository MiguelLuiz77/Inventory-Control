public class Produto {

    private String nome;
    private boolean disponivel;
    private int quantidade;

    public Produto(String nome, boolean disponivel, int quantidade) {
        this.nome = nome;
        this.disponivel = disponivel;
        this.quantidade = quantidade;
    }

    public void cadastrarProduto() {
    if (disponivel) {
        System.out.println( this.quantidade + " " + this.nome + " foram cadastrados(as) no sistema!");
    } else {
        System.out.println( this.quantidade + " " + this.nome + " Não podem ser cadastrados(as)," +
                " pois estão indisponíveis.");
    }
    }

    public void adicionarQuantidade(int valorQueChegou) {
        this.quantidade += valorQueChegou;
    }

    public void retirarQuantidade(int valorRetirado) {
        this.quantidade -= valorRetirado;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

}
