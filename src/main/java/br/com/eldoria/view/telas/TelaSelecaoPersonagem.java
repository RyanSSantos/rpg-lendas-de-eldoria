package br.com.eldoria.view.telas;

import br.com.eldoria.model.personagem.Personagem;
import br.com.eldoria.view.EstiloEldoria;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Consumer;

public class TelaSelecaoPersonagem extends JPanel {
    private final Consumer<String> aoContinuar;
    private final Map<String, JPanel> cartoes = new HashMap<>();
    private final JButton continuar;
    private final JLabel instrucao;
    private String tipoSelecionado;

    public TelaSelecaoPersonagem(
            List<Personagem> personagens,
            Consumer<String> aoContinuar,
            Runnable voltar) {
        if (personagens == null || personagens.isEmpty() || aoContinuar == null || voltar == null) {
            throw new IllegalArgumentException("Personagens e ações da tela de seleção são obrigatórios.");
        }
        this.aoContinuar = aoContinuar;

        setBackground(EstiloEldoria.FUNDO);
        setLayout(new BorderLayout(18, 18));
        setBorder(BorderFactory.createEmptyBorder(28, 32, 24, 32));

        JPanel cabecalho = new JPanel();
        cabecalho.setOpaque(false);
        cabecalho.setLayout(new BoxLayout(cabecalho, BoxLayout.Y_AXIS));
        JLabel titulo = EstiloEldoria.criarTitulo("Escolha seu herói", 32);
        titulo.setAlignmentX(CENTER_ALIGNMENT);
        instrucao = EstiloEldoria.criarTexto("Selecione um personagem para ver seus atributos.", 15);
        instrucao.setAlignmentX(CENTER_ALIGNMENT);
        cabecalho.add(titulo);
        cabecalho.add(Box.createVerticalStrut(8));
        cabecalho.add(instrucao);
        add(cabecalho, BorderLayout.NORTH);

        JPanel grade = new JPanel(new GridLayout(1, personagens.size(), 16, 0));
        grade.setOpaque(false);
        for (Personagem personagem : personagens) {
            grade.add(criarCartao(personagem));
        }
        add(grade, BorderLayout.CENTER);

        JPanel rodape = new JPanel(new FlowLayout(FlowLayout.CENTER, 14, 0));
        rodape.setOpaque(false);
        JButton voltarBotao = EstiloEldoria.criarBotao("Voltar");
        continuar = EstiloEldoria.criarBotao("Iniciar batalha");
        continuar.setEnabled(false);
        voltarBotao.addActionListener(evento -> voltar.run());
        continuar.addActionListener(evento -> {
            if (tipoSelecionado != null) {
                this.aoContinuar.accept(tipoSelecionado);
            }
        });
        rodape.add(voltarBotao);
        rodape.add(continuar);
        add(rodape, BorderLayout.SOUTH);
    }

    public void limparSelecao() {
        tipoSelecionado = null;
        instrucao.setText("Selecione um personagem para ver seus atributos.");
        continuar.setEnabled(false);
        for (JPanel cartao : cartoes.values()) {
            cartao.setBorder(criarBorda(false));
        }
    }

    private JPanel criarCartao(Personagem personagem) {
        String tipo = personagem.getClasse().toLowerCase(Locale.ROOT);
        JPanel cartao = new JPanel();
        cartao.setBackground(EstiloEldoria.PAINEL);
        cartao.setBorder(criarBorda(false));
        cartao.setLayout(new BoxLayout(cartao, BoxLayout.Y_AXIS));

        JLabel nome = EstiloEldoria.criarTitulo(personagem.getNome(), 25);
        nome.setAlignmentX(CENTER_ALIGNMENT);
        JLabel classe = EstiloEldoria.criarTexto("Classe: " + personagem.getClasse(), 15);
        classe.setAlignmentX(CENTER_ALIGNMENT);
        JLabel atributos = EstiloEldoria.criarTexto(
                "<html><div style='text-align:center'>Vida: " + personagem.getVidaMaxima()
                        + "<br>Ataque: " + personagem.getAtaque()
                        + "<br>Defesa: " + personagem.getDefesa()
                        + "<br>Energia: " + personagem.getEnergiaMaxima()
                        + "<br>Especial: " + personagem.getHabilidadeEspecial()
                        + "</div></html>", 14);
        atributos.setAlignmentX(CENTER_ALIGNMENT);
        JButton selecionar = EstiloEldoria.criarBotao("Selecionar");
        selecionar.setAlignmentX(CENTER_ALIGNMENT);
        selecionar.addActionListener(evento -> selecionar(tipo));

        cartao.add(nome);
        cartao.add(Box.createVerticalStrut(6));
        cartao.add(classe);
        cartao.add(Box.createVerticalStrut(22));
        cartao.add(atributos);
        cartao.add(Box.createVerticalGlue());
        cartao.add(selecionar);
        cartoes.put(tipo, cartao);
        return cartao;
    }

    private void selecionar(String tipo) {
        tipoSelecionado = tipo;
        instrucao.setText("Selecionado: " + tipo.substring(0, 1).toUpperCase(Locale.ROOT) + tipo.substring(1));
        continuar.setEnabled(true);
        for (Map.Entry<String, JPanel> entrada : cartoes.entrySet()) {
            entrada.getValue().setBorder(criarBorda(entrada.getKey().equals(tipo)));
        }
    }

    private javax.swing.border.Border criarBorda(boolean selecionado) {
        return BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        selecionado ? EstiloEldoria.DOURADO : EstiloEldoria.DOURADO.darker(),
                        selecionado ? 3 : 1),
                BorderFactory.createEmptyBorder(18, 18, 18, 18));
    }
}
