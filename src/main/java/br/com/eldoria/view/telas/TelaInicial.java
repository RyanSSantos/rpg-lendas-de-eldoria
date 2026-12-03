package br.com.eldoria.view.telas;

import br.com.eldoria.view.EstiloEldoria;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.Dimension;
import java.awt.FlowLayout;

public class TelaInicial extends JPanel {
    public TelaInicial(Runnable iniciarJogo, Runnable comoJogar, Runnable sair) {
        if (iniciarJogo == null || comoJogar == null || sair == null) {
            throw new IllegalArgumentException("As ações da tela inicial são obrigatórias.");
        }

        setBackground(EstiloEldoria.FUNDO);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        add(Box.createVerticalGlue());

        JLabel titulo = EstiloEldoria.criarTitulo("Lendas de Eldoria", 42);
        titulo.setAlignmentX(CENTER_ALIGNMENT);
        add(titulo);

        JLabel subtitulo = EstiloEldoria.criarTexto("Uma jornada de coragem e magia", 18);
        subtitulo.setAlignmentX(CENTER_ALIGNMENT);
        add(Box.createVerticalStrut(12));
        add(subtitulo);
        add(Box.createVerticalStrut(38));

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 14, 0));
        botoes.setOpaque(false);
        JButton iniciar = EstiloEldoria.criarBotao("Iniciar jogo");
        JButton ajuda = EstiloEldoria.criarBotao("Como jogar");
        JButton sairBotao = EstiloEldoria.criarBotao("Sair");
        Dimension tamanho = new Dimension(160, 48);
        iniciar.setPreferredSize(tamanho);
        ajuda.setPreferredSize(tamanho);
        sairBotao.setPreferredSize(tamanho);
        iniciar.addActionListener(evento -> iniciarJogo.run());
        ajuda.addActionListener(evento -> comoJogar.run());
        sairBotao.addActionListener(evento -> sair.run());
        botoes.add(iniciar);
        botoes.add(ajuda);
        botoes.add(sairBotao);
        botoes.setAlignmentX(CENTER_ALIGNMENT);
        add(botoes);
        add(Box.createVerticalGlue());
    }
}
