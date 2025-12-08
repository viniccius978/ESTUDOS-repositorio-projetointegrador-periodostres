package br.com.sistemafrota.view.tipoDespesa;

import br.com.sistemafrota.controller.TipoDespesaController;
import br.com.sistemafrota.model.TipoDespesa;
import br.com.sistemafrota.view.components.Theme;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ListagemTipoDespesa extends JInternalFrame {

    private JTable tabela;
    private DefaultTableModel modelo;
    private TipoDespesaController controller;

    public ListagemTipoDespesa() {
        super("Listagem de Tipos de Despesa", true, true, true, true);
        setSize(500, 400);
        controller = new TipoDespesaController();

        // Aplica o tema escuro à janela
        getContentPane().setBackground(Theme.BACKGROUND_PRIMARY);
        setBorder(BorderFactory.createLineBorder(Theme.BORDER_COLOR));

        setLayout(new BorderLayout());

        // Configuração da tabela de tipos de despesa
        modelo = new DefaultTableModel(new Object[]{"ID", "Descrição"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabela = new JTable(modelo);
        styleTable();

        JScrollPane scrollPane = new JScrollPane(tabela);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(Theme.BACKGROUND_PRIMARY);
        scrollPane.setBackground(Theme.BACKGROUND_PRIMARY);

        // Painel de botões de ação
        JPanel panelBotoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelBotoes.setBackground(Theme.BACKGROUND_SECONDARY);
        
        JButton btnEditar = createStyledButton("Editar");
        JButton btnExcluir = createStyledButton("Excluir");
        panelBotoes.add(btnEditar);
        panelBotoes.add(btnExcluir);
        add(panelBotoes, BorderLayout.SOUTH);

        add(scrollPane, BorderLayout.CENTER);

        // Ações dos botões
        btnEditar.addActionListener(e -> editarTipoDespesa());
        btnExcluir.addActionListener(e -> excluirTipoDespesa());

        carregarTiposDespesa();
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

    // Carrega ou recarrega os dados dos tipos de despesa na tabela.
    private void carregarTiposDespesa() {
        modelo.setRowCount(0);
        List<TipoDespesa> tipos = controller.listarTodos();
        for (TipoDespesa tipo : tipos) {
            modelo.addRow(new Object[]{tipo.getIdTipo(), tipo.getDescricao()});
        }
    }

    // Abre uma caixa de diálogo para editar o tipo de despesa selecionado.
    private void editarTipoDespesa() {
        int linhaSelecionada = tabela.getSelectedRow();
        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um tipo de despesa para editar.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = (int) modelo.getValueAt(linhaSelecionada, 0);
        String descricaoAtual = (String) modelo.getValueAt(linhaSelecionada, 1);

        String novaDescricao = JOptionPane.showInputDialog(this, "Digite a nova descrição:", descricaoAtual);

        if (novaDescricao != null && !novaDescricao.trim().isEmpty()) {
            try {
                TipoDespesa tipoAtualizado = new TipoDespesa(id, novaDescricao);
                controller.atualizar(tipoAtualizado); 
                JOptionPane.showMessageDialog(this, "Tipo de despesa atualizado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                carregarTiposDespesa();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erro ao atualizar: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // Exclui o tipo de despesa selecionado na tabela após confirmação.
    private void excluirTipoDespesa() {
        int linhaSelecionada = tabela.getSelectedRow();
        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um tipo de despesa para excluir.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = (int) modelo.getValueAt(linhaSelecionada, 0);
        int confirmacao = JOptionPane.showConfirmDialog(this, "Tem certeza que deseja excluir este tipo de despesa?", "Confirmação", JOptionPane.YES_NO_OPTION);

        if (confirmacao == JOptionPane.YES_OPTION) {
            try {
                controller.deletar(id);
                JOptionPane.showMessageDialog(this, "Tipo de despesa excluído com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                carregarTiposDespesa();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erro ao excluir: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
