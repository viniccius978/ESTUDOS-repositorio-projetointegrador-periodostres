package br.com.sistemafrota.view;

import br.com.sistemafrota.view.components.ImageDesktopPane;
import br.com.sistemafrota.view.components.Theme;
import br.com.sistemafrota.view.listagens.ListagemFuncionarios;
import br.com.sistemafrota.view.listagens.ListagemVeiculo;
import br.com.sistemafrota.view.movimentacao.FormMovimentacao;
import br.com.sistemafrota.view.relatorios.TelaRelatorios;
import br.com.sistemafrota.view.tipoDespesa.FormTipoDespesa;
import br.com.sistemafrota.view.tipoDespesa.ListagemTipoDespesa;
import br.com.sistemafrota.view.veiculo.FormCadastroVeiculo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.beans.PropertyVetoException;

public class TelaPrincipal extends JFrame {
    private JDesktopPane desktopPane;

    // Classe interna para o botão da Sidebar.
    private static class SidebarButton extends JButton {
        public SidebarButton(String text) {
            super(text);
            setForeground(Theme.TEXT_COLOR);
            setFont(new Font("Segoe UI", Font.BOLD, 16));
            setHorizontalAlignment(SwingConstants.LEFT);
            setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
            setContentAreaFilled(false);
            setFocusPainted(false);
            setOpaque(true);
            setBackground(Theme.SIDEBAR_BG);
            setCursor(new Cursor(Cursor.HAND_CURSOR));

            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    setBackground(Theme.SIDEBAR_HOVER_BG);
                }
                @Override
                public void mouseExited(MouseEvent e) {
                    setBackground(Theme.SIDEBAR_BG);
                }
            });
        }
    }

    public TelaPrincipal() {
        super("GynLog - Sistema de Gestão de Frota");
        setSize(1280, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        try {
            setLayout(new BorderLayout());

            // Painel da barra lateral
            JPanel sidebar = new JPanel();
            sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
            sidebar.setBackground(Theme.SIDEBAR_BG);
            sidebar.setPreferredSize(new Dimension(200, 0));

            SidebarButton btnCadastros = new SidebarButton("Cadastros");
            SidebarButton btnLancamentos = new SidebarButton("Lançamentos");
            SidebarButton btnConsultas = new SidebarButton("Consultas");
            SidebarButton btnRelatorios = new SidebarButton("Relatórios");
            SidebarButton btnFuncionarios = new SidebarButton("Funcionários");

            sidebar.add(Box.createVerticalStrut(30));
            sidebar.add(btnCadastros);
            sidebar.add(Box.createVerticalStrut(10));
            sidebar.add(btnLancamentos);
            sidebar.add(Box.createVerticalStrut(10));
            sidebar.add(btnConsultas);
            sidebar.add(Box.createVerticalStrut(10));
            sidebar.add(btnRelatorios);
            sidebar.add(Box.createVerticalGlue());
            sidebar.add(btnFuncionarios);
            sidebar.add(Box.createVerticalStrut(20));

            add(sidebar, BorderLayout.WEST);

            // Área de trabalho principal com imagem de fundo
            desktopPane = new ImageDesktopPane("/images/background.jpg");
            add(desktopPane, BorderLayout.CENTER);

            // Menus pop-up para os botões da sidebar
            JPopupMenu popupCadastros = createStyledPopupMenu();
            popupCadastros.add(createStyledMenuItem("Cadastro de Veículos")).addActionListener(e -> abrirJanela(FormCadastroVeiculo.class));
            popupCadastros.add(createStyledMenuItem("Cadastro de Tipo de Despesa")).addActionListener(e -> abrirJanela(FormTipoDespesa.class));

            JPopupMenu popupConsultas = createStyledPopupMenu();
            popupConsultas.add(createStyledMenuItem("Gerenciar Frota")).addActionListener(e -> abrirJanela(ListagemVeiculo.class));
            popupConsultas.add(createStyledMenuItem("Gerenciar Tipos de Despesa")).addActionListener(e -> abrirJanela(ListagemTipoDespesa.class));

            // Ações dos botões
            btnCadastros.addActionListener(e -> popupCadastros.show(btnCadastros, btnCadastros.getWidth(), 0));
            btnLancamentos.addActionListener(e -> abrirJanela(FormMovimentacao.class));
            btnConsultas.addActionListener(e -> popupConsultas.show(btnConsultas, btnConsultas.getWidth(), 0));
            btnRelatorios.addActionListener(e -> abrirJanela(TelaRelatorios.class));
            btnFuncionarios.addActionListener(e -> abrirJanela(ListagemFuncionarios.class));

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Ocorreu um erro crítico ao iniciar a aplicação:\n" + e.getMessage(), "Erro Fatal", JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }
    }

    // Cria um menu pop-up estilizado para combinar com a sidebar.
    private JPopupMenu createStyledPopupMenu() {
        JPopupMenu popupMenu = new JPopupMenu();
        popupMenu.setBackground(Theme.SIDEBAR_BG);
        popupMenu.setBorder(BorderFactory.createLineBorder(Theme.SIDEBAR_HOVER_BG, 1));
        return popupMenu;
    }

    // Cria um item de menu estilizado para combinar com o pop-up.
    private JMenuItem createStyledMenuItem(String text) {
        JMenuItem menuItem = new JMenuItem(text);
        menuItem.setFont(Theme.FONT_LABEL);
        menuItem.setForeground(Theme.TEXT_COLOR);
        menuItem.setBackground(Theme.SIDEBAR_BG);
        menuItem.setOpaque(true);
        menuItem.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        // Define a cor de fundo para o estado de "hover" (mouse sobre o item)
        menuItem.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                menuItem.setBackground(Theme.SIDEBAR_HOVER_BG);
            }
            @Override
            public void mouseExited(MouseEvent e) {
                menuItem.setBackground(Theme.SIDEBAR_BG);
            }
        });

        return menuItem;
    }

    // Abre uma nova janela interna, garantindo que apenas uma instância de cada tipo seja aberta.
    private <T extends JInternalFrame> void abrirJanela(Class<T> clazz) {
        try {
            for (JInternalFrame frame : desktopPane.getAllFrames()) {
                if (frame.getClass().equals(clazz)) {
                    frame.setSelected(true);
                    return;
                }
            }
            T novaJanela = clazz.getDeclaredConstructor().newInstance();
            desktopPane.add(novaJanela);
            novaJanela.setVisible(true);
            novaJanela.setSelected(true);
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erro ao abrir a tela: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }

        SwingUtilities.invokeLater(() -> {
            new TelaLogin().setVisible(true);
        });
    }
}
