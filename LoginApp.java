import javax.swing.*;
import java.awt.*;

public class LoginApp extends JFrame {
    private JTextField campoUsuario;
    private JPasswordField campoSenha;
    private JButton botaoEntrar;

    public LoginApp() {
        setTitle("Login do Sistema");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        inicializarComponentes();
    }

    private void inicializarComponentes() {
        JPanel painel = new JPanel();
        painel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        JLabel titulo = new JLabel("Acesso ao Sistema de Estoque");
        titulo.setFont(new Font("Arial", Font.BOLD, 18));

        JLabel labelUsuario = new JLabel("Usuário:");
        JLabel labelSenha = new JLabel("Senha:");

        campoUsuario = new JTextField(15);
        campoSenha = new JPasswordField(15);

        botaoEntrar = new JButton("Entrar");

        gbc.insets = new Insets(10, 10, 10, 10);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        painel.add(titulo, gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = 1;
        painel.add(labelUsuario, gbc);

        gbc.gridx = 1;
        painel.add(campoUsuario, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        painel.add(labelSenha, gbc);

        gbc.gridx = 1;
        painel.add(campoSenha, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        painel.add(botaoEntrar, gbc);

        add(painel);

        botaoEntrar.addActionListener(e -> fazerLogin());
    }

    private void fazerLogin() {
        String usuario = campoUsuario.getText();
        String senha = new String(campoSenha.getPassword());

        if (usuario.equals("admin") && senha.equals("1234")) {
            JOptionPane.showMessageDialog(this, "Login realizado com sucesso!");
            dispose();
            MenuApp.abrirSistema();
        } else {
            JOptionPane.showMessageDialog(this, "Usuário ou senha inválidos.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            LoginApp login = new LoginApp();
            login.setVisible(true);
        });
    }
}