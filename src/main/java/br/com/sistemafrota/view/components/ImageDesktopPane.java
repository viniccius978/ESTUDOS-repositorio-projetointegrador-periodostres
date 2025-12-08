package br.com.sistemafrota.view.components;

import javax.swing.*;
import java.awt.*;
import java.net.URL;

public class ImageDesktopPane extends JDesktopPane {

    private Image backgroundImage;

    public ImageDesktopPane(String imagePath) {
        // Carrega a imagem de fundo de forma segura.
        URL url = getClass().getResource(imagePath);
        if (url != null) {
            backgroundImage = new ImageIcon(url).getImage();
        } else {
            System.err.println("Imagem de fundo não encontrada: " + imagePath);
            // Se a imagem não for encontrada, o fundo padrão do JDesktopPane será usado.
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        // Desenha a imagem de fundo, se ela foi carregada com sucesso.
        if (backgroundImage != null) {
            // A imagem é desenhada para cobrir todo o painel.
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
    }
}
