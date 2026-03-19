public class Venda {
    private int idProduto;
    private String nomeProduto;
    private int quantidadeVendida;
    private double precoUnitario;
    private String data;

    public Venda(int idProduto, String nomeProduto, int quantidadeVendida, double precoUnitario, String data) {
        this.idProduto = idProduto;
        this.nomeProduto = nomeProduto;
        this.quantidadeVendida = quantidadeVendida;
        this.precoUnitario = precoUnitario;
        this.data = data;
    }

    public int getIdProduto() {
        return idProduto;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public int getQuantidadeVendida() {
        return quantidadeVendida;
    }

    public double getPrecoUnitario() {
        return precoUnitario;
    }

    public String getData() {
        return data;
    }

    public double getTotalVenda() {
        return quantidadeVendida * precoUnitario;
    }

    public String toFileString() {
        return idProduto + ";" + nomeProduto + ";" + quantidadeVendida + ";" + precoUnitario + ";" + data;
    }
}