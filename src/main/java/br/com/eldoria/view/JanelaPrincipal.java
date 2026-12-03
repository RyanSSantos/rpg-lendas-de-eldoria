package br.com.eldoria.view;

import br.com.eldoria.controller.BatalhaController;
import br.com.eldoria.controller.JogoController;
import br.com.eldoria.model.personagem.Personagem;
import br.com.eldoria.patterns.factory.PersonagemFactory;
import br.com.eldoria.patterns.factory.PersonagemFactoryPadrao;
import br.com.eldoria.view.telas.TelaBatalha;
import br.com.eldoria.view.telas.TelaInicial;
import br.com.eldoria.view.telas.TelaResultado;
import br.com.eldoria.view.telas.TelaSelecaoPersonagem;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import java.awt.CardLayout;
import java.awt.Dimension;
import java.util.List;

public class JanelaPrincipal extends JFrame {
    private static final String TELA_INICIAL = "inicio";
    private static final String TELA_SELECAO = "selecao";
    private static final String TELA_BATALHA = "batalha";
    private static final String TELA_RESULTADO = "resultado";

    private final JogoController jogoController = new JogoController();
    private final CardLayout navegacao = new CardLayout();
    private final JPanel conteudo = new JPanel(navegacao);
    private final TelaSelecaoPersonagem telaSelecao;
    private TelaBatalha telaBatalha;
    private TelaResultado telaResultado;

    public JanelaPrincipal() {
        super("Lendas de Eldoria");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(900, 620));
        setPreferredSize(new Dimension(1080, 740));
        setLocationByPlatform(true);

        conteudo.setBackground(EstiloEldoria.FUNDO);
        conteudo.setBorder(BorderFactory.createLineBorder(EstiloEldoria.DOURADO.darker()));

        TelaInicial telaInicial = new TelaInicial(
                this::mostrarSelecao,
                this::mostrarComoJogar,
                this::dispose);
        PersonagemFactory fabricaPersonagens = new PersonagemFactoryPadrao();
        List<Personagem> opcoesPersonagens = List.of(
                fabricaPersonagens.criarPersonagem("guerreiro"),
                fabricaPersonagens.criarPersonagem("mago"),
                fabricaPersonagens.criarPersonagem("arqueiro"));
        telaSelecao = new TelaSelecaoPersonagem(
                opcoesPersonagens,
                this::iniciarBatalha,
                () -> navegacao.show(conteudo, TELA_INICIAL));

        conteudo.add(telaInicial, TELA_INICIAL);
        conteudo.add(telaSelecao, TELA_SELECAO);
        setContentPane(conteudo);
        pack();
        setLocationRelativeTo(null);
    }

    private void mostrarSelecao() {
        telaSelecao.limparSelecao();
        navegacao.show(conteudo, TELA_SELECAO);
    }

    private void iniciarBatalha(String tipoPersonagem) {
        try {
            jogoController.selecionarPersonagem(tipoPersonagem);
            exibirBatalha(jogoController.iniciarBatalha());
        } catch (IllegalArgumentException | IllegalStateException erro) {
            JOptionPane.showMessageDialog(this, erro.getMessage(), "Não foi possível iniciar", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void exibirBatalha(BatalhaController batalhaController) {
        if (telaBatalha != null) {
            conteudo.remove(telaBatalha);
        }
        telaBatalha = new TelaBatalha(batalhaController, this::finalizarBatalha);
        conteudo.add(telaBatalha, TELA_BATALHA);
        navegacao.show(conteudo, TELA_BATALHA);
    }

    private void finalizarBatalha(boolean vitoria) {
        if (vitoria && jogoController.avancarFase()) {
            exibirBatalha(jogoController.getBatalhaController());
            return;
        }
        mostrarResultado(vitoria);
    }

    private void mostrarResultado(boolean vitoria) {
        if (telaResultado != null) {
            conteudo.remove(telaResultado);
        }
        telaResultado = new TelaResultado(
                vitoria,
                this::mostrarSelecao,
                () -> navegacao.show(conteudo, TELA_INICIAL));
        conteudo.add(telaResultado, TELA_RESULTADO);
        navegacao.show(conteudo, TELA_RESULTADO);
    }

    private void mostrarComoJogar() {
        JOptionPane.showMessageDialog(this,
                "Escolha um herói e enfrente o inimigo por turnos.\n"
                        + "Atacar causa dano; Defender reduz o próximo golpe recebido.\n"
                        + "A habilidade especial consome energia; poções recuperam vida.\n"
                        + "Vença as quatro fases, incluindo o confronto final contra o Dragão.",
                "Como jogar", JOptionPane.INFORMATION_MESSAGE);
    }
}
