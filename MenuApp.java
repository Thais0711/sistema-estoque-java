import javax.swing.*;

public class MenuApp {
    public static void abrirSistema() {
        Estoque estoque = new Estoque();
        estoque.carregarDeArquivo("estoque.txt");
        estoque.carregarVendasDeArquivo("vendas.txt");

        SwingUtilities.invokeLater(() -> {
            PainelEstoque painel = new PainelEstoque(estoque);
            painel.setVisible(true);
        });
    }
}