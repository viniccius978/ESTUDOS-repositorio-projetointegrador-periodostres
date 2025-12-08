package br.com.sistemafrota.view.listagens;

import br.com.sistemafrota.controller.UsuarioController;
import br.com.sistemafrota.model.Usuario;
import br.com.sistemafrota.view.components.Theme;
import br.com.sistemafrota.view.funcionario.FormCadastroFuncionario;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class ListagemFuncionarios extends JInternalFrame {

    private JTable tabela;
    private DefaultTableModel modeloTabela;
    private UsuarioController usuarioController;
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public ListagemFuncionarios() {
        super("Gerenciar Funcionários", true, true, true, true);
        setSize(800, 450);
        setLayout(new BorderLayout());
        
        // Aplica o tema escuro à janela
        getContentPane().setBackground(Theme.BACKGROUND_PRIMARY);
        setBorder(BorderFactory.createLineBorder(Theme.BORDER_COLOR));

        usuarioController = new UsuarioController();

        // Configuração da tabela de funcionários
        modeloTabela = new DefaultTableModel(new Object[]{"Nome", "CPF", "Usuário", "Data de Nascimento"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabela = new JTable(modeloTabela);
        styleTable();

        JScrollPane scrollPane = new JScrollPane(tabela);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(Theme.BACKGROUND_PRIMARY);
        scrollPane.setBackground(Theme.BACKGROUND_PRIMARY);

        // Painel de botões de ação
        JPanel panelBotoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelBotoes.setBackground(Theme.BACKGROUND_SECONDARY);
        
        JButton btnAdicionar = createStyledButton("Adicionar");
        JButton btnEditar = createStyledButton("Editar");
        JButton btnExcluir = createStyledButton("Excluir");
        
        panelBotoes.add(btnAdicionar);
        panelBotoes.add(btnEditar);
        panelBotoes.add(btnExcluir);

        add(scrollPane, BorderLayout.CENTER);
        add(panelBotoes, BorderLayout.SOUTH);

        // Ações dos botões
        btnAdicionar.addActionListener(e -> abrirFormulario(null));
        btnEditar.addActionListener(e -> editarSelecionado());
        btnExcluir.addActionListener(e -> excluirSelecionado());
        
        // Atualiza a tabela sempre que a janela ganha foco
        addInternalFrameListener(new javax.swing.event.InternalFrameAdapter() {
            public void internalFrameActivated(javax.swing.event.InternalFrameEvent evt) {
                carregarFuncionarios();
            }
        });

        carregarFuncionarios();
    }

    // Aplica o estilo do tema à tabela e ao seu cabeçalho.
    private void styleTable() {
        tabela.setBackground(Theme.BACKGROUND_PRIMARY);
        tabela.setForeground(Theme.TEXT_COLOR);
        tabela.setGridColor(Theme.TABLE_GRID_COLOR);
        tabela.setSelectionBackground(Theme.TABLE_SELECTION_BG);
        tabela.setSelectionForeground(Theme.TEXT_COLOR);
        tabela.setFont(Theme.FONT_LABEL);
        tabela.setRowHeight(30);
        tabela.setOpaque(true);

        tabela.getTableHeader().setBackground(Theme.TABLE_HEADER_BG);
        tabela.getTableHeader().setForeground(Theme.LIGHT_TEXT_COLOR);
        tabela.getTableHeader().setFont(Theme.FONT_BUTTON);
        tabela.getTableHeader().setBorder(BorderFactory.createLineBorder(Theme.BORDER_COLOR));
        tabela.getTableHeader().setOpaque(true);

        // Renderizador para garantir que as cores de fundo e texto sejam aplicadas corretamente.
        DefaultTableCellRenderer cellRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                c.setBackground(isSelected ? Theme.TABLE_SELECTION_BG : Theme.BACKGROUND_PRIMARY);
                c.setForeground(Theme.TEXT_COLOR);
                return c;
            }
        };
        
        for (int i = 0; i < tabela.getColumnCount(); i++) {
            tabela.getColumnModel().getColumn(i).setCellRenderer(cellRenderer);
        }
    }

    // Cria um botão estilizado com as cores e fontes do tema.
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

    // Carrega ou recarrega os dados dos funcionários na tabela.
    private void carregarFuncionarios() {
        modeloTabela.setRowCount(0);
        List<Usuario> usuarios = usuarioController.getUsuarios();
        for (Usuario u : usuarios) {
            modeloTabela.addRow(new Object[]{
                u.getNome(), 
                u.getCpf(), 
                u.getUsuario(),
                u.getDataNascimento().format(DATE_FORMATTER)
            });
        }
    }

    // Abre o formulário de cadastro/edição para um determinado usuário.
    private void abrirFormulario(Usuario usuario) {
        FormCadastroFuncionario form = new FormCadastroFuncionario(usuario);
        getDesktopPane().add(form);
        form.setVisible(true);
        try {
            form.setSelected(true);
        } catch (java.beans.PropertyVetoException e) {
            // Ignora a exceção, pois não é crítica para a funcionalidade.
        }
    }

    // Abre o formulário para editar o funcionário selecionado na tabela.
    private void editarSelecionado() {
        int linhaSelecionada = tabela.getSelectedRow();
        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um funcionário para editar.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String cpf = (String) modeloTabela.getValueAt(linhaSelecionada, 1);
        usuarioController.getUsuarios().stream()
                .filter(u -> u.getCpf().equals(cpf))
                .findFirst()
                .ifPresent(this::abrirFormulario);
    }

    // Exclui o funcionário selecionado na tabela após confirmação.
    private void excluirSelecionado() {
        int linhaSelecionada = tabela.getSelectedRow();
        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um funcionário para excluir.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String nome = (String) modeloTabela.getValueAt(linhaSelecionada, 0);
        int confirmacao = JOptionPane.showConfirmDialog(this, "Tem certeza que deseja excluir o funcionário: " + nome + "?", "Confirmar Exclusão", JOptionPane.YES_NO_OPTION);

        if (confirmacao == JOptionPane.YES_OPTION) {
            String cpf = (String) modeloTabela.getValueAt(linhaSelecionada, 1);
            usuarioController.excluir(cpf);
            carregarFuncionarios();
            JOptionPane.showMessageDialog(this, "Funcionário excluído com sucesso.", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}
