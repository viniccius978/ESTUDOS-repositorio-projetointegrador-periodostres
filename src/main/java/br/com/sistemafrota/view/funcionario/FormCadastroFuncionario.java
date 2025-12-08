package br.com.sistemafrota.view.funcionario;

import br.com.sistemafrota.controller.UsuarioController;
import br.com.sistemafrota.model.Usuario;
import br.com.sistemafrota.view.components.Theme;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class FormCadastroFuncionario extends JInternalFrame {

    private JTextField txtNome, txtCpf, txtUsuario;
    private JPasswordField txtSenha;
    private JTextField txtDataNascimento; // Alterado para JTextField

    private UsuarioController usuarioController;
    private Usuario usuarioParaEditar = null;
    private String cpfOriginal = null;

    public FormCadastroFuncionario(Usuario usuario) {
        super(usuario == null ? "Novo Funcionário" : "Editar Funcionário", true, true, true, true);
        this.usuarioParaEditar = usuario;
        if (usuario != null) {
            this.cpfOriginal = usuario.getCpf();
        }

        setSize(500, 380);
        setLayout(new BorderLayout(10, 10));
        usuarioController = new UsuarioController();

        getContentPane().setBackground(Theme.BACKGROUND_PRIMARY);
        setBorder(BorderFactory.createLineBorder(Theme.BORDER_COLOR));

        JPanel panelCampos = new JPanel(new GridBagLayout());
        panelCampos.setBackground(Theme.BACKGROUND_PRIMARY);
        panelCampos.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0; panelCampos.add(createStyledLabel("Nome:"), gbc);
        gbc.gridx = 1; txtNome = createStyledTextField(); panelCampos.add(txtNome, gbc);

        gbc.gridx = 0; gbc.gridy = 1; panelCampos.add(createStyledLabel("CPF:"), gbc);
        gbc.gridx = 1; txtCpf = createStyledTextField(); panelCampos.add(txtCpf, gbc);

        gbc.gridx = 0; gbc.gridy = 2; panelCampos.add(createStyledLabel("Data de Nasc:"), gbc);
        gbc.gridx = 1; txtDataNascimento = createStyledDateField(); panelCampos.add(txtDataNascimento, gbc); // Usando novo método

        gbc.gridx = 0; gbc.gridy = 3; panelCampos.add(createStyledLabel("Usuário:"), gbc);
        gbc.gridx = 1; txtUsuario = createStyledTextField(); panelCampos.add(txtUsuario, gbc);

        gbc.gridx = 0; gbc.gridy = 4; panelCampos.add(createStyledLabel("Senha:"), gbc);
        gbc.gridx = 1; txtSenha = createStyledPasswordField(); panelCampos.add(txtSenha, gbc);
        if (usuario != null) {
            txtSenha.setToolTipText("Deixe em branco para não alterar a senha");
        }

        JPanel panelBotoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelBotoes.setBackground(Theme.BACKGROUND_PRIMARY);
        JButton btnSalvar = createStyledButton("Salvar");
        JButton btnCancelar = createStyledButton("Cancelar");
        panelBotoes.add(btnSalvar);
        panelBotoes.add(btnCancelar);

        add(panelCampos, BorderLayout.CENTER);
        add(panelBotoes, BorderLayout.SOUTH);

        btnSalvar.addActionListener(e -> salvar());
        btnCancelar.addActionListener(e -> dispose());

        if (usuarioParaEditar != null) {
            preencherCampos();
        }
    }

    // --- Métodos de Estilização ---
    private JLabel createStyledLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(Theme.FONT_LABEL);
        label.setForeground(Theme.TEXT_COLOR);
        return label;
    }

    private JTextField createStyledTextField() {
        JTextField textField = new JTextField(25);
        styleField(textField);
        return textField;
    }

    private JPasswordField createStyledPasswordField() {
        JPasswordField passwordField = new JPasswordField(25);
        styleField(passwordField);
        return passwordField;
    }

    private JTextField createStyledDateField() { // Novo método para campo de data
        JTextField dateField = new JTextField(25);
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

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFont(Theme.FONT_BUTTON);
        button.setBackground(Theme.ACCENT_COLOR);
        button.setForeground(Theme.TEXT_COLOR);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

    // --- Lógica de Negócio ---
    private void preencherCampos() {
        txtNome.setText(usuarioParaEditar.getNome());
        txtCpf.setText(usuarioParaEditar.getCpf());
        txtDataNascimento.setText(usuarioParaEditar.getDataNascimento().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))); // Usando setText
        txtUsuario.setText(usuarioParaEditar.getUsuario());
    }

    private void salvar() {
        String nome = txtNome.getText();
        String cpf = txtCpf.getText();
        String dataStr = txtDataNascimento.getText();
        String usuario = txtUsuario.getText();
        String senha = new String(txtSenha.getPassword());

        if (nome.isEmpty() || cpf.isEmpty() || dataStr.isEmpty() || usuario.isEmpty()) { // dataStr.contains("_") removido
            JOptionPane.showMessageDialog(this, "Todos os campos, exceto a senha, são obrigatórios.", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (usuarioParaEditar == null && senha.isEmpty()) {
            JOptionPane.showMessageDialog(this, "A senha é obrigatória para novos cadastros.", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate dataNascimento = LocalDate.parse(dataStr, formatter);

            boolean sucesso;
            if (usuarioParaEditar == null) {
                sucesso = usuarioController.cadastrar(nome, cpf, dataNascimento, usuario, senha);
            } else {
                sucesso = usuarioController.atualizar(cpfOriginal, nome, cpf, dataNascimento, usuario, senha);
            }

            if (sucesso) {
                JOptionPane.showMessageDialog(this, "Funcionário salvo com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Usuário ou CPF já cadastrado.", "Erro", JOptionPane.ERROR_MESSAGE);
            }

        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "Formato de data inválido. Use dd/MM/yyyy.", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
}
