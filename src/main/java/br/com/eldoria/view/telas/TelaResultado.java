package br.com.eldoria.view.telas;

import br.com.eldoria.view.EstiloEldoria;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.FlowLayout;

public class TelaResultado extends JPanel {
    public TelaResultado(boolean vitoria, Runnable jogarNovamente, Runnable voltarAoMenu) {
        if (jogarNovamente == null || voltarAoMenu == null) {
            throw new IllegalArgumentException("As ações da tela de resultado são obrigatórias.");
        }

        setBackground(EstiloEldoria.FUNDO);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        add(Box.createVerticalGlue());

        JLabel titulo = EstiloEldoria.criarTitulo(vitoria ? "Vitória!" : "Derrota", 42);
        titulo.setAlignmentX(CENTER_ALIGNMENT);
        JLabel mensagem = EstiloEldoria.criarTexto(
                vitoria ? "Você superou este desafio." : "Sua jornada chegou ao fim nesta batalha.", 17);
        mensagem.setAlignmentX(CENTER_ALIGNMENT);
        add(titulo);
        add(Box.createVerticalStrut(12));
        add(mensagem);
        add(Box.createVerticalStrut(34));

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 14, 0));
        botoes.setOpaque(false);
        JButton novamente = EstiloEldoria.criarBotao("Jogar novamente");
        JButton menu = EstiloEldoria.criarBotao("Menu principal");
        novamente.addActionListener(evento -> jogarNovamente.run());
        menu.addActionListener(evento -> voltarAoMenu.run());
        botoes.add(novamente);
        botoes.add(menu);
        botoes.setAlignmentX(CENTER_ALIGNMENT);
        add(botoes);
        add(Box.createVerticalGlue());
    }
}
