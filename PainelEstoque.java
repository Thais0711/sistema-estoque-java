import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PainelEstoque extends JFrame {
    private final Estoque estoque;

    private JTable tabelaProdutos;
    private JTable tabelaVendas;

    private DefaultTableModel modeloProdutos;
    private DefaultTableModel modeloVendas;

    private JTextField campoBusca;

    private JLabel cardTotalProdutos;
    private JLabel cardQuantidadeItens;
    private JLabel cardValorEstoque;
    private JLabel cardTotalVendas;

    private GraficoEstoquePanel graficoPanel;

    public PainelEstoque(Estoque estoque) {
        this.estoque = estoque;

        setTitle("Sistema Profissional de Estoque");
        setSize(1300, 760);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(1150, 650));

        inicializarComponentes();
        atualizarTudo();
    }

    private void inicializarComponentes() {
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(245, 247, 250));

        add(criarMenuLateral(), BorderLayout.WEST);
        add(criarConteudoPrincipal(), BorderLayout.CENTER);
    }

    private JPanel criarMenuLateral() {
        JPanel menu = new JPanel(new BorderLayout());
        menu.setPreferredSize(new Dimension(230, 0));
        menu.setBackground(new Color(24, 28, 36));

        JPanel topo = new JPanel();
        topo.setOpaque(false);
        topo.setBorder(BorderFactory.createEmptyBorder(25, 20, 25, 20));
        topo.setLayout(new BoxLayout(topo, BoxLayout.Y_AXIS));

        JLabel titulo = new JLabel("ESTOQUE PRO");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Arial", Font.BOLD, 22));

        JLabel subtitulo = new JLabel("Dashboard + vendas");
        subtitulo.setForeground(new Color(170, 178, 189));
        subtitulo.setFont(new Font("Arial", Font.PLAIN, 13));

        topo.add(titulo);
        topo.add(Box.createVerticalStrut(8));
        topo.add(subtitulo);

        JPanel centro = new JPanel(new GridLayout(7, 1, 0, 12));
        centro.setOpaque(false);
        centro.setBorder(BorderFactory.createEmptyBorder(20, 15, 20, 15));

        JButton btnDashboard = criarBotaoMenu("Dashboard");
        JButton btnAdicionar = criarBotaoMenu("Adicionar Produto");
        JButton btnEditar = criarBotaoMenu("Editar Produto");
        JButton btnRemover = criarBotaoMenu("Remover Produto");
        JButton btnVenda = criarBotaoMenu("Registrar Venda");
        JButton btnSalvar = criarBotaoMenu("Salvar Dados");
        JButton btnAtualizar = criarBotaoMenu("Atualizar Painel");

        btnDashboard.addActionListener(e -> atualizarTudo());
        btnAdicionar.addActionListener(e -> adicionarProduto());
        btnEditar.addActionListener(e -> editarProduto());
        btnRemover.addActionListener(e -> removerProduto());
        btnVenda.addActionListener(e -> registrarVenda());
        btnSalvar.addActionListener(e -> salvarDados());
        btnAtualizar.addActionListener(e -> atualizarTudo());

        centro.add(btnDashboard);
        centro.add(btnAdicionar);
        centro.add(btnEditar);
        centro.add(btnRemover);
        centro.add(btnVenda);
        centro.add(btnSalvar);
        centro.add(btnAtualizar);

        JPanel rodape = new JPanel();
        rodape.setOpaque(false);
        rodape.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));
        rodape.setLayout(new BoxLayout(rodape, BoxLayout.Y_AXIS));

        JLabel info1 = new JLabel("Java Swing");
        info1.setForeground(new Color(170, 178, 189));
        info1.setFont(new Font("Arial", Font.PLAIN, 12));

        JLabel info2 = new JLabel("Projeto profissional");
        info2.setForeground(new Color(170, 178, 189));
        info2.setFont(new Font("Arial", Font.PLAIN, 12));

        rodape.add(info1);
        rodape.add(Box.createVerticalStrut(5));
        rodape.add(info2);

        menu.add(topo, BorderLayout.NORTH);
        menu.add(centro, BorderLayout.CENTER);
        menu.add(rodape, BorderLayout.SOUTH);

        return menu;
    }

    private JPanel criarConteudoPrincipal() {
        JPanel conteudo = new JPanel(new BorderLayout());
        conteudo.setOpaque(false);

        JPanel topo = new JPanel();
        topo.setOpaque(false);
        topo.setLayout(new BoxLayout(topo, BoxLayout.Y_AXIS));
        topo.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));

        topo.add(criarCabecalho());
        topo.add(Box.createVerticalStrut(18));
        topo.add(criarCards());

        conteudo.add(topo, BorderLayout.NORTH);
        conteudo.add(criarCentroComAbas(), BorderLayout.CENTER);

        return conteudo;
    }

    private JPanel criarCabecalho() {
        JPanel cabecalho = new JPanel(new BorderLayout());
        cabecalho.setOpaque(false);

        JPanel textos = new JPanel();
        textos.setOpaque(false);
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));

        JLabel titulo = new JLabel("Dashboard de Controle de Estoque");
        titulo.setFont(new Font("Arial", Font.BOLD, 28));
        titulo.setForeground(new Color(33, 37, 41));

        JLabel descricao = new JLabel("Gerencie produtos, acompanhe vendas e visualize o estoque em gráfico.");
        descricao.setFont(new Font("Arial", Font.PLAIN, 14));
        descricao.setForeground(new Color(108, 117, 125));

        textos.add(titulo);
        textos.add(Box.createVerticalStrut(6));
        textos.add(descricao);

        JPanel areaBusca = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        areaBusca.setOpaque(false);

        campoBusca = new JTextField(22);
        campoBusca.setPreferredSize(new Dimension(220, 36));
        campoBusca.setFont(new Font("Arial", Font.PLAIN, 14));

        JButton btnBuscar = criarBotaoAcao("Buscar");
        JButton btnLimpar = criarBotaoAcao("Limpar");

        btnBuscar.addActionListener(e -> buscarProduto());
        btnLimpar.addActionListener(e -> {
            campoBusca.setText("");
            atualizarTudo();
        });

        areaBusca.add(new JLabel("Pesquisar:"));
        areaBusca.add(campoBusca);
        areaBusca.add(btnBuscar);
        areaBusca.add(btnLimpar);

        cabecalho.add(textos, BorderLayout.WEST);
        cabecalho.add(areaBusca, BorderLayout.EAST);

        return cabecalho;
    }

    private JPanel criarCards() {
        JPanel cards = new JPanel(new GridLayout(1, 4, 18, 0));
        cards.setOpaque(false);

        cardTotalProdutos = new JLabel("0");
        cardQuantidadeItens = new JLabel("0");
        cardValorEstoque = new JLabel("R$ 0,00");
        cardTotalVendas = new JLabel("R$ 0,00");

        cards.add(criarCard("Produtos cadastrados", cardTotalProdutos));
        cards.add(criarCard("Quantidade total", cardQuantidadeItens));
        cards.add(criarCard("Valor total do estoque", cardValorEstoque));
        cards.add(criarCard("Total em vendas", cardTotalVendas));

        return cards;
    }

    private JPanel criarCard(String titulo, JLabel valorLabel) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 233, 238)),
                BorderFactory.createEmptyBorder(18, 18, 18, 18)
        ));

        JLabel tituloLabel = new JLabel(titulo);
        tituloLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        tituloLabel.setForeground(new Color(108, 117, 125));

        valorLabel.setFont(new Font("Arial", Font.BOLD, 24));
        valorLabel.setForeground(new Color(33, 37, 41));

        JLabel rodape = new JLabel("Atualizado em tempo real");
        rodape.setFont(new Font("Arial", Font.PLAIN, 12));
        rodape.setForeground(new Color(160, 167, 175));

        card.add(tituloLabel, BorderLayout.NORTH);
        card.add(valorLabel, BorderLayout.CENTER);
        card.add(rodape, BorderLayout.SOUTH);

        return card;
    }

    private JTabbedPane criarCentroComAbas() {
        JTabbedPane abas = new JTabbedPane();
        abas.setFont(new Font("Arial", Font.BOLD, 14));
        abas.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));

        abas.addTab("Produtos", criarPainelProdutos());
        abas.addTab("Gráfico", criarPainelGrafico());
        abas.addTab("Vendas", criarPainelVendas());

        return abas;
    }

    private JPanel criarPainelProdutos() {
        JPanel area = new JPanel(new BorderLayout());
        area.setBackground(Color.WHITE);
        area.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 233, 238)),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        JLabel titulo = new JLabel("Lista de Produtos");
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        titulo.setForeground(new Color(33, 37, 41));
        titulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 12, 0));

        modeloProdutos = new DefaultTableModel(
                new Object[]{"ID", "Nome", "Quantidade", "Preço Unitário", "Total em Estoque"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelaProdutos = new JTable(modeloProdutos);
        estilizarTabela(tabelaProdutos);

        JScrollPane scrollPane = new JScrollPane(tabelaProdutos);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        botoes.setOpaque(false);
        botoes.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 0));

        JButton btnAdicionar = criarBotaoAcao("Adicionar");
        JButton btnEditar = criarBotaoAcao("Editar");
        JButton btnRemover = criarBotaoAcao("Remover");
        JButton btnSalvar = criarBotaoAcao("Salvar");

        btnAdicionar.addActionListener(e -> adicionarProduto());
        btnEditar.addActionListener(e -> editarProduto());
        btnRemover.addActionListener(e -> removerProduto());
        btnSalvar.addActionListener(e -> salvarDados());

        botoes.add(btnAdicionar);
        botoes.add(btnEditar);
        botoes.add(btnRemover);
        botoes.add(btnSalvar);

        area.add(titulo, BorderLayout.NORTH);
        area.add(scrollPane, BorderLayout.CENTER);
        area.add(botoes, BorderLayout.SOUTH);

        return area;
    }

    private JPanel criarPainelGrafico() {
        JPanel area = new JPanel(new BorderLayout());
        area.setBackground(Color.WHITE);
        area.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 233, 238)),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        JLabel titulo = new JLabel("Gráfico de Quantidade em Estoque");
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        titulo.setForeground(new Color(33, 37, 41));
        titulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 12, 0));

        graficoPanel = new GraficoEstoquePanel(estoque);

        area.add(titulo, BorderLayout.NORTH);
        area.add(graficoPanel, BorderLayout.CENTER);

        return area;
    }

    private JPanel criarPainelVendas() {
        JPanel area = new JPanel(new BorderLayout());
        area.setBackground(Color.WHITE);
        area.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 233, 238)),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        JLabel titulo = new JLabel("Histórico de Vendas");
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        titulo.setForeground(new Color(33, 37, 41));
        titulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 12, 0));

        modeloVendas = new DefaultTableModel(
                new Object[]{"ID Produto", "Produto", "Qtd Vendida", "Preço Unitário", "Total", "Data"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelaVendas = new JTable(modeloVendas);
        estilizarTabela(tabelaVendas);

        JScrollPane scrollPane = new JScrollPane(tabelaVendas);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        botoes.setOpaque(false);
        botoes.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 0));

        JButton btnRegistrarVenda = criarBotaoAcao("Registrar Venda");
        JButton btnSalvar = criarBotaoAcao("Salvar");

        btnRegistrarVenda.addActionListener(e -> registrarVenda());
        btnSalvar.addActionListener(e -> salvarDados());

        botoes.add(btnRegistrarVenda);
        botoes.add(btnSalvar);

        area.add(titulo, BorderLayout.NORTH);
        area.add(scrollPane, BorderLayout.CENTER);
        area.add(botoes, BorderLayout.SOUTH);

        return area;
    }

    private void estilizarTabela(JTable tabela) {
        tabela.setRowHeight(32);
        tabela.setFont(new Font("Arial", Font.PLAIN, 14));
        tabela.setSelectionBackground(new Color(220, 235, 252));
        tabela.setSelectionForeground(Color.BLACK);
        tabela.setGridColor(new Color(235, 238, 242));
        tabela.setShowHorizontalLines(true);
        tabela.setShowVerticalLines(false);
        tabela.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        tabela.getTableHeader().setBackground(new Color(248, 249, 250));
        tabela.getTableHeader().setForeground(new Color(52, 58, 64));
        tabela.getTableHeader().setReorderingAllowed(false);
    }

    private JButton criarBotaoMenu(String texto) {
        JButton botao = new JButton(texto);
        botao.setFocusPainted(false);
        botao.setBackground(new Color(36, 42, 52));
        botao.setForeground(Color.WHITE);
        botao.setFont(new Font("Arial", Font.BOLD, 14));
        botao.setBorder(BorderFactory.createEmptyBorder(14, 18, 14, 18));
        botao.setHorizontalAlignment(SwingConstants.LEFT);
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return botao;
    }

    private JButton criarBotaoAcao(String texto) {
        JButton botao = new JButton(texto);
        botao.setFocusPainted(false);
        botao.setBackground(new Color(52, 120, 246));
        botao.setForeground(Color.WHITE);
        botao.setFont(new Font("Arial", Font.BOLD, 13));
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return botao;
    }

    private void atualizarTudo() {
        atualizarTabelaProdutos();
        atualizarTabelaVendas();
        atualizarCards();
        graficoPanel.repaint();
    }

    private void atualizarTabelaProdutos() {
        modeloProdutos.setRowCount(0);

        for (Produto produto : estoque.getProdutos()) {
            double totalProduto = produto.getQuantidade() * produto.getPreco();

            modeloProdutos.addRow(new Object[]{
                    produto.getId(),
                    produto.getNome(),
                    produto.getQuantidade(),
                    String.format("R$ %.2f", produto.getPreco()),
                    String.format("R$ %.2f", totalProduto)
            });
        }
    }

    private void atualizarTabelaVendas() {
        modeloVendas.setRowCount(0);

        for (Venda venda : estoque.getVendas()) {
            modeloVendas.addRow(new Object[]{
                    venda.getIdProduto(),
                    venda.getNomeProduto(),
                    venda.getQuantidadeVendida(),
                    String.format("R$ %.2f", venda.getPrecoUnitario()),
                    String.format("R$ %.2f", venda.getTotalVenda()),
                    venda.getData()
            });
        }
    }

    private void atualizarCards() {
        cardTotalProdutos.setText(String.valueOf(estoque.getProdutos().size()));
        cardQuantidadeItens.setText(String.valueOf(estoque.getQuantidadeTotalItens()));
        cardValorEstoque.setText("R$ " + String.format("%.2f", estoque.getValorTotalEstoque()));
        cardTotalVendas.setText("R$ " + String.format("%.2f", estoque.getTotalVendas()));
    }

    private void buscarProduto() {
        String termo = campoBusca.getText().trim().toLowerCase();

        modeloProdutos.setRowCount(0);

        for (Produto produto : estoque.getProdutos()) {
            boolean encontrou = String.valueOf(produto.getId()).contains(termo)
                    || produto.getNome().toLowerCase().contains(termo);

            if (encontrou) {
                double totalProduto = produto.getQuantidade() * produto.getPreco();

                modeloProdutos.addRow(new Object[]{
                        produto.getId(),
                        produto.getNome(),
                        produto.getQuantidade(),
                        String.format("R$ %.2f", produto.getPreco()),
                        String.format("R$ %.2f", totalProduto)
                });
            }
        }
    }

    private void adicionarProduto() {
        try {
            String idTexto = JOptionPane.showInputDialog(this, "Digite o ID do produto:");
            if (idTexto == null) return;
            int id = Integer.parseInt(idTexto);

            if (estoque.buscarPorId(id) != null) {
                JOptionPane.showMessageDialog(this, "Já existe um produto com esse ID.");
                return;
            }

            String nome = JOptionPane.showInputDialog(this, "Digite o nome do produto:");
            if (nome == null || nome.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nome inválido.");
                return;
            }

            String quantidadeTexto = JOptionPane.showInputDialog(this, "Digite a quantidade:");
            if (quantidadeTexto == null) return;
            int quantidade = Integer.parseInt(quantidadeTexto);

            String precoTexto = JOptionPane.showInputDialog(this, "Digite o preço:");
            if (precoTexto == null) return;
            double preco = Double.parseDouble(precoTexto.replace(",", "."));

            Produto produto = new Produto(id, nome, quantidade, preco);
            estoque.adicionarProduto(produto);

            atualizarTudo();
            JOptionPane.showMessageDialog(this, "Produto adicionado com sucesso.");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Digite valores numéricos válidos.");
        }
    }

    private void editarProduto() {
        int linhaSelecionada = tabelaProdutos.getSelectedRow();

        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um produto na tabela.");
            return;
        }

        try {
            int id = (int) modeloProdutos.getValueAt(linhaSelecionada, 0);
            Produto produto = estoque.buscarPorId(id);

            if (produto == null) {
                JOptionPane.showMessageDialog(this, "Produto não encontrado.");
                return;
            }

            String nome = JOptionPane.showInputDialog(this, "Novo nome:", produto.getNome());
            if (nome == null || nome.trim().isEmpty()) return;

            String quantidadeTexto = JOptionPane.showInputDialog(this, "Nova quantidade:", produto.getQuantidade());
            if (quantidadeTexto == null) return;
            int quantidade = Integer.parseInt(quantidadeTexto);

            String precoTexto = JOptionPane.showInputDialog(this, "Novo preço:", produto.getPreco());
            if (precoTexto == null) return;
            double preco = Double.parseDouble(precoTexto.replace(",", "."));

            produto.setNome(nome);
            produto.setQuantidade(quantidade);
            produto.setPreco(preco);

            atualizarTudo();
            JOptionPane.showMessageDialog(this, "Produto atualizado com sucesso.");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Digite valores válidos.");
        }
    }

    private void removerProduto() {
        int linhaSelecionada = tabelaProdutos.getSelectedRow();

        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um produto para remover.");
            return;
        }

        int id = (int) modeloProdutos.getValueAt(linhaSelecionada, 0);

        int confirmacao = JOptionPane.showConfirmDialog(
                this,
                "Deseja remover o produto selecionado?",
                "Confirmar remoção",
                JOptionPane.YES_NO_OPTION
        );

        if (confirmacao == JOptionPane.YES_OPTION) {
            boolean removido = estoque.removerProduto(id);

            if (removido) {
                atualizarTudo();
                JOptionPane.showMessageDialog(this, "Produto removido com sucesso.");
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao remover produto.");
            }
        }
    }

    private void registrarVenda() {
        try {
            String idTexto = JOptionPane.showInputDialog(this, "Digite o ID do produto vendido:");
            if (idTexto == null) return;
            int id = Integer.parseInt(idTexto);

            Produto produto = estoque.buscarPorId(id);

            if (produto == null) {
                JOptionPane.showMessageDialog(this, "Produto não encontrado.");
                return;
            }

            String quantidadeTexto = JOptionPane.showInputDialog(
                    this,
                    "Digite a quantidade vendida de \"" + produto.getNome() + "\":"
            );
            if (quantidadeTexto == null) return;
            int quantidade = Integer.parseInt(quantidadeTexto);

            if (quantidade <= 0) {
                JOptionPane.showMessageDialog(this, "A quantidade deve ser maior que zero.");
                return;
            }

            if (quantidade > produto.getQuantidade()) {
                JOptionPane.showMessageDialog(this, "Estoque insuficiente para essa venda.");
                return;
            }

            boolean sucesso = estoque.registrarVenda(id, quantidade);

            if (sucesso) {
                atualizarTudo();
                JOptionPane.showMessageDialog(this, "Venda registrada com sucesso.");
            } else {
                JOptionPane.showMessageDialog(this, "Não foi possível registrar a venda.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Digite valores numéricos válidos.");
        }
    }

    private void salvarDados() {
        estoque.salvarEmArquivo("estoque.txt");
        estoque.salvarVendasEmArquivo("vendas.txt");
        JOptionPane.showMessageDialog(this, "Dados salvos com sucesso.");
    }

    class GraficoEstoquePanel extends JPanel {
        private Estoque estoque;

        public GraficoEstoquePanel(Estoque estoque) {
            this.estoque = estoque;
            setBackground(Color.WHITE);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int largura = getWidth();
            int altura = getHeight();

            g2.setColor(new Color(90, 96, 105));
            g2.setFont(new Font("Arial", Font.PLAIN, 13));

            if (estoque.getProdutos().isEmpty()) {
                g2.drawString("Nenhum produto cadastrado para exibir no gráfico.", 30, 40);
                return;
            }

            int margemEsquerda = 60;
            int margemInferior = 60;
            int margemSuperior = 30;
            int margemDireita = 30;

            int areaLargura = largura - margemEsquerda - margemDireita;
            int areaAltura = altura - margemSuperior - margemInferior;

            int maxQuantidade = 1;
            for (Produto produto : estoque.getProdutos()) {
                if (produto.getQuantidade() > maxQuantidade) {
                    maxQuantidade = produto.getQuantidade();
                }
            }

            g2.setColor(new Color(210, 214, 220));
            g2.drawLine(margemEsquerda, margemSuperior, margemEsquerda, margemSuperior + areaAltura);
            g2.drawLine(margemEsquerda, margemSuperior + areaAltura, margemEsquerda + areaLargura, margemSuperior + areaAltura);

            int quantidadeProdutos = estoque.getProdutos().size();
            int larguraBarra = Math.max(40, areaLargura / Math.max(quantidadeProdutos * 2, 1));
            int espacamento = larguraBarra;

            int x = margemEsquerda + 20;

            for (Produto produto : estoque.getProdutos()) {
                int alturaBarra = (int) ((double) produto.getQuantidade() / maxQuantidade * (areaAltura - 20));
                int y = margemSuperior + areaAltura - alturaBarra;

                g2.setColor(new Color(52, 120, 246));
                g2.fillRoundRect(x, y, larguraBarra, alturaBarra, 12, 12);

                g2.setColor(new Color(60, 60, 60));
                g2.setFont(new Font("Arial", Font.BOLD, 12));
                g2.drawString(String.valueOf(produto.getQuantidade()), x + 8, y - 8);

                g2.setFont(new Font("Arial", Font.PLAIN, 12));
                String nome = produto.getNome();
                if (nome.length() > 10) {
                    nome = nome.substring(0, 10) + "...";
                }
                g2.drawString(nome, x, margemSuperior + areaAltura + 20);

                x += larguraBarra + espacamento;
            }
        }
    }
}