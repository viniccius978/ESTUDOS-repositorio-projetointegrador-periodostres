package br.com.sistemafrota.view;

import br.com.sistemafrota.controller.UsuarioController;
import br.com.sistemafrota.model.Usuario;
import br.com.sistemafrota.view.components.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class TelaLogin extends JFrame {

    private CardLayout cardLayout = new CardLayout();
    private JPanel mainPanel;

    // Campos de Login
    private JTextField txtLoginUsuario;
    private JPasswordField txtLoginSenha;

    // Campos de Cadastro
    private JTextField txtCadastroNome, txtCadastroCpf, txtCadastroUsuario;
    private JPasswordField txtCadastroSenha;
    private JTextField txtCadastroDataNascimento;

    private UsuarioController usuarioController = new UsuarioController();

    public TelaLogin() {
        super("GynLog - Acesso ao Sistema");
        setSize(480, 380); // Aumentei a altura para melhor espaçamento
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Painel principal com gradiente
        mainPanel = new JPanel(cardLayout) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                GradientPaint gp = new GradientPaint(0, 0, Theme.BACKGROUND_PRIMARY, 0, getHeight(), Theme.BACKGROUND_SECONDARY);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };

        mainPanel.add(createLoginPanel(), "LOGIN");
        mainPanel.add(createCadastroPanel(), "CADASTRO");

        add(mainPanel);
    }

    private JPanel createLoginPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setOpaque(false);
        panel.setBorder(new EmptyBorder(30, 40, 30, 40));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 5, 10, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("Acessar Sistema");
        title.setFont(Theme.FONT_TITLE);
        title.setForeground(Theme.TEXT_COLOR);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(title, gbc);

        gbc.gridy = 1; gbc.gridwidth = 1; gbc.anchor = GridBagConstraints.LINE_END;
        panel.add(createStyledLabel("Usuário:"), gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.LINE_START;
        txtLoginUsuario = createStyledTextField();
        panel.add(txtLoginUsuario, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.anchor = GridBagConstraints.LINE_END;
        panel.add(createStyledLabel("Senha:"), gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.LINE_START;
        txtLoginSenha = createStyledPasswordField();
        panel.add(txtLoginSenha, gbc);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        buttonPanel.setOpaque(false);
        JButton btnLogin = createStyledButton("Login", Theme.ACCENT_COLOR, new Insets(10, 30, 10, 30));
        JButton btnIrParaCadastro = createStyledButton("Cadastrar", Theme.BACKGROUND_SECONDARY, new Insets(10, 30, 10, 30));
        buttonPanel.add(btnLogin);
        buttonPanel.add(btnIrParaCadastro);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2; gbc.anchor = GridBagConstraints.CENTER; gbc.fill = GridBagConstraints.NONE;
        panel.add(buttonPanel, gbc);

        btnLogin.addActionListener(e -> autenticarUsuario());
        btnIrParaCadastro.addActionListener(e -> cardLayout.show(mainPanel, "CADASTRO"));

        return panel;
    }

    private JPanel createCadastroPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setOpaque(false);
        panel.setBorder(new EmptyBorder(20, 25, 20, 25));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 5, 6, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("Novo Usuário");
        title.setFont(Theme.FONT_TITLE);
        title.setForeground(Theme.TEXT_COLOR);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(title, gbc);

        gbc.gridy++; gbc.gridwidth = 1; gbc.anchor = GridBagConstraints.LINE_END;
        panel.add(createStyledLabel("Nome:"), gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.LINE_START;
        txtCadastroNome = createStyledTextField();
        panel.add(txtCadastroNome, gbc);

        gbc.gridx = 0; gbc.gridy++;
        panel.add(createStyledLabel("CPF:"), gbc);
        gbc.gridx = 1;
        txtCadastroCpf = createStyledTextField();
        panel.add(txtCadastroCpf, gbc);

        gbc.gridx = 0; gbc.gridy++;
        panel.add(createStyledLabel("Data de Nasc:"), gbc);
        gbc.gridx = 1;
        txtCadastroDataNascimento = createStyledDateField();
        panel.add(txtCadastroDataNascimento, gbc);

        gbc.gridx = 0; gbc.gridy++;
        panel.add(createStyledLabel("Usuário:"), gbc);
        gbc.gridx = 1;
        txtCadastroUsuario = createStyledTextField();
        panel.add(txtCadastroUsuario, gbc);

        gbc.gridx = 0; gbc.gridy++;
        panel.add(createStyledLabel("Senha:"), gbc);
        gbc.gridx = 1;
        txtCadastroSenha = createStyledPasswordField();
        panel.add(txtCadastroSenha, gbc);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        buttonPanel.setOpaque(false);
        JButton btnCadastrar = createStyledButton("Confirmar", Theme.ACCENT_COLOR, new Insets(10, 25, 10, 25));
        JButton btnVoltarLogin = createStyledButton("Voltar", Theme.BACKGROUND_SECONDARY, new Insets(10, 25, 10, 25));
        buttonPanel.add(btnCadastrar);
        buttonPanel.add(btnVoltarLogin);

        gbc.gridx = 0; gbc.gridy++; gbc.gridwidth = 2; gbc.anchor = GridBagConstraints.CENTER;
        panel.add(buttonPanel, gbc);

        btnCadastrar.addActionListener(e -> cadastrarUsuario());
        btnVoltarLogin.addActionListener(e -> cardLayout.show(mainPanel, "LOGIN"));

        return panel;
    }

    // --- Métodos de Estilização ---
    private JLabel createStyledLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(Theme.FONT_LABEL);
        label.setForeground(Theme.TEXT_COLOR);
        return label;
    }

    private JTextField createStyledTextField() {
        JTextField textField = new JTextField(20);
        styleField(textField);
        return textField;
    }

    private JPasswordField createStyledPasswordField() {
        JPasswordField passwordField = new JPasswordField(20);
        styleField(passwordField);
        return passwordField;
    }

    private JTextField createStyledDateField() {
        JTextField dateField = new JTextField(20);
        styleField(dateField);
        dateField.setToolTipText("Formato: dd/MM/yyyy");
        return dateField;
    }

    private void styleField(JTextField field) {
        field.setBackground(Theme.BACKGROUND_SECONDARY);
        field.setForeground(Theme.TEXT_COLOR);
        field.setCaretColor(Theme.ACCENT_COLOR);
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER_COLOR),
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        field.setFont(Theme.FONT_LABEL);
    }

    private JButton createStyledButton(String text, Color background, Insets padding) {
        JButton button = new JButton(text);
        button.setFont(Theme.FONT_BUTTON);
        button.setBackground(background);
        button.setForeground(Theme.TEXT_COLOR);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(padding));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }
    
    private void autenticarUsuario() {
        String usuario = txtLoginUsuario.getText();
        String senha = new String(txtLoginSenha.getPassword());

        Usuario usuarioAutenticado = usuarioController.autenticar(usuario, senha);

        if (usuarioAutenticado != null) {
            new TelaPrincipal().setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Usuário ou senha inválidos.", "Erro de Login", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cadastrarUsuario() {
        String nome = txtCadastroNome.getText();
        String cpf = txtCadastroCpf.getText();
        String dataStr = txtCadastroDataNascimento.getText();
        String usuario = txtCadastroUsuario.getText();
        String senha = new String(txtCadastroSenha.getPassword());

        if (nome.isEmpty() || cpf.isEmpty() || dataStr.isEmpty() || usuario.isEmpty() || senha.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos os campos são obrigatórios!", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }


        //Validação de formato de data

        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate dataNascimento = LocalDate.parse(dataStr, formatter);

            boolean sucesso = usuarioController.cadastrar(nome, cpf, dataNascimento, usuario, senha);

            if (sucesso) {
                JOptionPane.showMessageDialog(this, "Usuário cadastrado com sucesso! Faça o login.", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                cardLayout.show(mainPanel, "LOGIN");
            } else {
                JOptionPane.showMessageDialog(this, "Usuário ou CPF já existe.", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "Formato de data inválido. Use dd/MM/yyyy.", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
}
