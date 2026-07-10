import java.util.ArrayList;

public class Estoque {
    private ArrayList<Produto> listaProdutos;

    public Estoque(ArrayList<Produto> listaProdutos) {
        this.listaProdutos = listaProdutos;
    }

    public void adicionarProduto(Produto p) {
        this.listaProdutos.add(p);
    }

    public int quantidadeTotal() {
        int total = 0;
        for (Produto p : this.listaProdutos) {
            total += p.getQuantidade();
        }
        return total;
    }

    public int quantidadesTipos() {
        return this.listaProdutos.size();
    }

    public void registrarEntrada(String nomeProcurado, int quantidadeNova) {
        for (Produto p : listaProdutos) {
            if (p.getNome().equalsIgnoreCase(nomeProcurado)) {
                p.adicionarQuantidade(quantidadeNova);
                System.out.println("Quantidade de " + nomeProcurado + " atualizado(a) com sucesso!");
                return;
            }
        }

    }

    public void registrarSaida(String nomeProcurado, int quantidadeRetirada) {
        for (Produto p : listaProdutos) {
            if (p.getNome().equalsIgnoreCase(nomeProcurado)) {
                if (p.getQuantidade() >= quantidadeRetirada) {
                    p.retirarQuantidade(quantidadeRetirada);
                    System.out.println("Quantidade de " + nomeProcurado + " foi retirado(a)!");
                    return;
                } else {
                    System.out.println("Não há unidades suficentes para essa saida.");
                }
            }
        }
        System.out.println("Não possuimos este produto aqui.");
    }

    public void estoqueBaixo() {
        for (Produto p : this.listaProdutos) {
            if (p.getQuantidade() < 10) {
                System.out.println("O produto " + p.getNome() + " está abaixo do necessário!");
            } else {
                System.out.println("O produto " + p.getNome() + " está perfeitamente abastecido!");
            }
        }
    }
        public void mostrarListaProdutos () {
            if (this.listaProdutos.isEmpty()) {
                System.out.println("O estoque está completamente vazio.");
                return;
            }
            System.out.println("---- LISTA DE PRODUTOS NO ESTOQUE ----");
            for (Produto p : this.listaProdutos) {
                System.out.println(" Produto: " + p.getNome() + " | Quantidade: " + p.getQuantidade());
            }
            System.out.println("--------------------------------------");
        }
    }

