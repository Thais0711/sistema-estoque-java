import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Estoque {
    private ArrayList<Produto> produtos;
    private ArrayList<Venda> vendas;

    public Estoque() {
        produtos = new ArrayList<>();
        vendas = new ArrayList<>();
    }

    public void adicionarProduto(Produto produto) {
        produtos.add(produto);
    }

    public ArrayList<Produto> getProdutos() {
        return produtos;
    }

    public ArrayList<Venda> getVendas() {
        return vendas;
    }

    public Produto buscarPorId(int id) {
        for (Produto produto : produtos) {
            if (produto.getId() == id) {
                return produto;
            }
        }
        return null;
    }

    public boolean removerProduto(int id) {
        Produto produto = buscarPorId(id);
        if (produto != null) {
            produtos.remove(produto);
            return true;
        }
        return false;
    }

    public void listarProdutos() {
        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
            return;
        }

        for (Produto produto : produtos) {
            System.out.println(produto);
        }
    }

    public boolean registrarVenda(int idProduto, int quantidadeVendida) {
        Produto produto = buscarPorId(idProduto);

        if (produto == null) {
            return false;
        }

        if (quantidadeVendida <= 0) {
            return false;
        }

        if (produto.getQuantidade() < quantidadeVendida) {
            return false;
        }

        boolean removido = produto.removerQuantidade(quantidadeVendida);

        if (removido) {
            String data = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
            Venda venda = new Venda(
                    produto.getId(),
                    produto.getNome(),
                    quantidadeVendida,
                    produto.getPreco(),
                    data
            );
            vendas.add(venda);
            return true;
        }

        return false;
    }

    public int getQuantidadeTotalItens() {
        int total = 0;
        for (Produto produto : produtos) {
            total += produto.getQuantidade();
        }
        return total;
    }

    public double getValorTotalEstoque() {
        double total = 0;
        for (Produto produto : produtos) {
            total += produto.getQuantidade() * produto.getPreco();
        }
        return total;
    }

    public Produto getProdutoMaisCaro() {
        if (produtos.isEmpty()) {
            return null;
        }

        Produto maisCaro = produtos.get(0);

        for (Produto produto : produtos) {
            if (produto.getPreco() > maisCaro.getPreco()) {
                maisCaro = produto;
            }
        }

        return maisCaro;
    }

    public double getTotalVendas() {
        double total = 0;
        for (Venda venda : vendas) {
            total += venda.getTotalVenda();
        }
        return total;
    }

    public void salvarEmArquivo(String nomeArquivo) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(nomeArquivo))) {
            for (Produto produto : produtos) {
                writer.write(produto.toFileString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Erro ao salvar estoque: " + e.getMessage());
        }
    }

    public void carregarDeArquivo(String nomeArquivo) {
        File arquivo = new File(nomeArquivo);

        if (!arquivo.exists()) {
            return;
        }

        produtos.clear();

        try (BufferedReader reader = new BufferedReader(new FileReader(nomeArquivo))) {
            String linha;

            while ((linha = reader.readLine()) != null) {
                String[] partes = linha.split(";");

                if (partes.length == 4) {
                    int id = Integer.parseInt(partes[0]);
                    String nome = partes[1];
                    int quantidade = Integer.parseInt(partes[2]);
                    double preco = Double.parseDouble(partes[3]);

                    produtos.add(new Produto(id, nome, quantidade, preco));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Erro ao carregar estoque: " + e.getMessage());
        }
    }

    public void salvarVendasEmArquivo(String nomeArquivo) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(nomeArquivo))) {
            for (Venda venda : vendas) {
                writer.write(venda.toFileString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Erro ao salvar vendas: " + e.getMessage());
        }
    }

    public void carregarVendasDeArquivo(String nomeArquivo) {
        File arquivo = new File(nomeArquivo);

        if (!arquivo.exists()) {
            return;
        }

        vendas.clear();

        try (BufferedReader reader = new BufferedReader(new FileReader(nomeArquivo))) {
            String linha;

            while ((linha = reader.readLine()) != null) {
                String[] partes = linha.split(";");

                if (partes.length == 5) {
                    int idProduto = Integer.parseInt(partes[0]);
                    String nomeProduto = partes[1];
                    int quantidadeVendida = Integer.parseInt(partes[2]);
                    double precoUnitario = Double.parseDouble(partes[3]);
                    String data = partes[4];

                    vendas.add(new Venda(idProduto, nomeProduto, quantidadeVendida, precoUnitario, data));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Erro ao carregar vendas: " + e.getMessage());
        }
    }
}