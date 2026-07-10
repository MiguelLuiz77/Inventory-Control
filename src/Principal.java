import java.util.ArrayList;

public class Principal {
    public void main(String[] args) {

        Estoque meuEstoque = new Estoque(new ArrayList<Produto>());

        meuEstoque.adicionarProduto(new Produto("Chocolate 50%", true, 1));
        meuEstoque.adicionarProduto(new Produto("Leite condensado", true, 10));
        meuEstoque.adicionarProduto(new Produto("Bolacha oreo", true, 10));
        meuEstoque.adicionarProduto(new Produto("Leite ninho", true, 10));


        int totalItens = meuEstoque.quantidadeTotal();
        int TotalTipos = meuEstoque.quantidadesTipos();

        System.out.println("---- E N T R A D A S ----");

        meuEstoque.registrarEntrada("Leite ninho", 5);
        meuEstoque.registrarEntrada("Bolacha oreo", 3);
        meuEstoque.registrarEntrada("Chocolate 50%", 8);
        meuEstoque.registrarEntrada("Leite condensado", 6);

        System.out.println("--------------------------------------");

        System.out.println("---- S A Í D A S ----");

        meuEstoque.registrarSaida("Leite ninho", 5);
        meuEstoque.registrarSaida("Leite condensado", 5);
        meuEstoque.registrarSaida("Bolacha oreo", 6);
        meuEstoque.registrarSaida("Leite ninho", 3);

        System.out.println("--------------------------------------");

        System.out.println("---- A L E R T A ----- ");

        meuEstoque.estoqueBaixo();

        System.out.println("--------------------------------------");

        meuEstoque.mostrarListaProdutos();
        System.out.println("Tipos de produtos cadastrados: " + meuEstoque.quantidadesTipos());
        System.out.println("Quantidade total de itens: " + meuEstoque.quantidadeTotal());
    }
}
