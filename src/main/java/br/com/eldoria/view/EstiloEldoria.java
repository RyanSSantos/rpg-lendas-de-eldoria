package br.com.eldoria.view;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Font;

public final class EstiloEldoria {
    public static final Color FUNDO = new Color(24, 27, 35);
    public static final Color PAINEL = new Color(38, 42, 52);
    public static final Color DOURADO = new Color(218, 179, 91);
    public static final Color TEXTO = new Color(239, 234, 220);
    public static final Color TEXTO_SECUNDARIO = new Color(186, 187, 190);
    public static final Color VERDE = new Color(85, 165, 111);
    public static final Color VERMELHO = new Color(184, 75, 70);

    private EstiloEldoria() {
    }

    public static JButton criarBotao(String texto) {
        JButton botao = new JButton(texto);
        botao.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        botao.setForeground(TEXTO);
        botao.setBackground(PAINEL);
        botao.setFocusPainted(false);
        botao.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(DOURADO, 1),
                BorderFactory.createEmptyBorder(10, 18, 10, 18)));
        botao.setCursor(java.awt.Cursor.getPredefinedCursor(java.awt.Cursor.HAND_CURSOR));
        return botao;
    }

    public static JLabel criarTitulo(String texto, int tamanho) {
        JLabel label = new JLabel(texto);
        label.setForeground(DOURADO);
        label.setFont(new Font(Font.SERIF, Font.BOLD, tamanho));
        return label;
    }

    public static JLabel criarTexto(String texto, int tamanho) {
        JLabel label = new JLabel(texto);
        label.setForeground(TEXTO);
        label.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, tamanho));
        return label;
    }

    public static JPanel criarPainel() {
        JPanel painel = new JPanel();
        painel.setBackground(FUNDO);
        return painel;
    }
}
