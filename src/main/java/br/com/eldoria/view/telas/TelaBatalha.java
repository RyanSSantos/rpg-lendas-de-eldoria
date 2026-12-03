package br.com.eldoria.view.telas;

import br.com.eldoria.controller.BatalhaController;
import br.com.eldoria.model.batalha.Batalha;
import br.com.eldoria.model.personagem.Personagem;
import br.com.eldoria.patterns.observer.EventoBatalha;
import br.com.eldoria.patterns.observer.ObservadorBatalha;
import br.com.eldoria.patterns.observer.TipoEventoBatalha;
import br.com.eldoria.view.EstiloEldoria;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.util.function.Consumer;

public class TelaBatalha extends JPanel implements ObservadorBatalha {
    private final BatalhaController batalha;
    private final Consumer<Boolean> aoTerminar;
    private final JProgressBar vidaJogador;
    private final JProgressBar energiaJogador;
    private final JProgressBar vidaInimigo;
    private final JLabel estado;
    private final JLabel fase;
    private final JLabel pocoes;
    private final JTextArea historico;
    private final JButton atacar;
    private final JButton defender;
    private final JButton especial;
    private final JButton pocao;
    private boolean resultadoExibido;

    public TelaBatalha(BatalhaController batalha, Consumer<Boolean> aoTerminar) {
        if (batalha == null || aoTerminar == null) {
            throw new IllegalArgumentException("A batalha e a ação de encerramento são obrigatórias.");
        }
        this.batalha = batalha;
        this.aoTerminar = aoTerminar;

        setBackground(EstiloEldoria.FUNDO);
        setLayout(new BorderLayout(16, 16));
        setBorder(BorderFactory.createEmptyBorder(22, 28, 22, 28));

        JPanel cabecalho = new JPanel();
        cabecalho.setOpaque(false);
        cabecalho.setLayout(new BoxLayout(cabecalho, BoxLayout.Y_AXIS));
        JLabel titulo = EstiloEldoria.criarTitulo("Batalha", 30);
        titulo.setAlignmentX(CENTER_ALIGNMENT);
        fase = EstiloEldoria.criarTexto(
                "Fase " + batalha.getNumeroFase() + " de " + batalha.getTotalFases(), 16);
        fase.setAlignmentX(CENTER_ALIGNMENT);
        estado = EstiloEldoria.criarTexto(batalha.getEstadoAtual(), 14);
        estado.setAlignmentX(CENTER_ALIGNMENT);
        cabecalho.add(titulo);
        cabecalho.add(Box.createVerticalStrut(5));
        cabecalho.add(fase);
        cabecalho.add(Box.createVerticalStrut(5));
        cabecalho.add(estado);
        cabecalho.add(Box.createVerticalStrut(5));
        pocoes = EstiloEldoria.criarTexto("", 14);
        pocoes.setAlignmentX(CENTER_ALIGNMENT);
        cabecalho.add(pocoes);
        add(cabecalho, BorderLayout.NORTH);

        JPanel combatentes = new JPanel(new BorderLayout(18, 0));
        combatentes.setOpaque(false);
        combatentes.add(criarPainelCombatente(
                batalha.getJogador().getNome(),
                "Jogador",
                vidaJogador = criarBarra(batalha.getJogador().getVidaMaxima(), EstiloEldoria.VERDE),
                energiaJogador = criarBarra(batalha.getJogador().getEnergiaMaxima(), EstiloEldoria.DOURADO)),
                BorderLayout.WEST);
        combatentes.add(criarPainelCombatente(
                batalha.getInimigo().getNome(),
                "Inimigo",
                vidaInimigo = criarBarra(batalha.getInimigo().getVidaMaxima(), EstiloEldoria.VERMELHO),
                null),
                BorderLayout.EAST);
        add(combatentes, BorderLayout.CENTER);

        historico = new JTextArea(8, 50);
        historico.setEditable(false);
        historico.setLineWrap(true);
        historico.setWrapStyleWord(true);
        historico.setBackground(EstiloEldoria.PAINEL);
        historico.setForeground(EstiloEldoria.TEXTO);
        historico.setFont(new java.awt.Font(java.awt.Font.MONOSPACED, java.awt.Font.PLAIN, 13));
        JScrollPane rolagem = new JScrollPane(historico);
        rolagem.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(EstiloEldoria.DOURADO.darker()),
                "Histórico da batalha"));
        rolagem.setPreferredSize(new Dimension(560, 170));

        atacar = EstiloEldoria.criarBotao("Atacar");
        defender = EstiloEldoria.criarBotao("Defender");
        especial = EstiloEldoria.criarBotao("Habilidade especial");
        pocao = EstiloEldoria.criarBotao("Usar poção (40)");
        atacar.addActionListener(evento -> executarAcao(batalha::atacar));
        defender.addActionListener(evento -> executarAcao(batalha::defender));
        especial.addActionListener(evento -> executarAcao(() -> {
            if (!batalha.usarHabilidadeEspecial()) {
                JOptionPane.showMessageDialog(this, "Energia insuficiente para usar a habilidade.",
                        "Ação indisponível", JOptionPane.INFORMATION_MESSAGE);
            }
        }));
        pocao.addActionListener(evento -> executarAcao(() -> {
            if (!batalha.usarPocao()) {
                JOptionPane.showMessageDialog(this, "Não há poções disponíveis ou sua vida já está cheia.",
                        "Ação indisponível", JOptionPane.INFORMATION_MESSAGE);
            }
        }));

        JPanel acoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 0));
        acoes.setOpaque(false);
        acoes.add(atacar);
        acoes.add(defender);
        acoes.add(especial);
        acoes.add(pocao);

        JPanel rodape = new JPanel();
        rodape.setOpaque(false);
        rodape.setLayout(new BoxLayout(rodape, BoxLayout.Y_AXIS));
        rodape.add(rolagem);
        rodape.add(Box.createVerticalStrut(14));
        rodape.add(acoes);
        add(rodape, BorderLayout.SOUTH);

        atualizarInformacoes();
        batalha.adicionarObservador(this);
    }

    @Override
    public void aoOcorrerEvento(EventoBatalha evento) {
        Runnable atualizar = () -> {
            historico.append(evento.mensagem() + System.lineSeparator());
            historico.setCaretPosition(historico.getDocument().getLength());
            atualizarInformacoes();
            if (!resultadoExibido
                    && (evento.tipo() == TipoEventoBatalha.VITORIA || evento.tipo() == TipoEventoBatalha.DERROTA)) {
                resultadoExibido = true;
                aoTerminar.accept(batalha.isVitoria());
            }
        };
        if (SwingUtilities.isEventDispatchThread()) {
            atualizar.run();
        } else {
            SwingUtilities.invokeLater(atualizar);
        }
    }

    private JPanel criarPainelCombatente(
            String nome,
            String papel,
            JProgressBar vida,
            JProgressBar energia) {
        JPanel painel = new JPanel();
        painel.setBackground(EstiloEldoria.PAINEL);
        painel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(EstiloEldoria.DOURADO.darker()),
                BorderFactory.createEmptyBorder(20, 22, 20, 22)));
        painel.setLayout(new BoxLayout(painel, BoxLayout.Y_AXIS));

        JLabel titulo = EstiloEldoria.criarTitulo(nome, 24);
        titulo.setAlignmentX(CENTER_ALIGNMENT);
        JLabel subtitulo = EstiloEldoria.criarTexto(papel, 14);
        subtitulo.setAlignmentX(CENTER_ALIGNMENT);
        JLabel vidaTexto = EstiloEldoria.criarTexto("Vida", 13);
        JLabel energiaTexto = EstiloEldoria.criarTexto("Energia", 13);
        painel.add(titulo);
        painel.add(Box.createVerticalStrut(5));
        painel.add(subtitulo);
        painel.add(Box.createVerticalStrut(26));
        painel.add(vidaTexto);
        painel.add(vida);
        if (energia != null) {
            painel.add(Box.createVerticalStrut(16));
            painel.add(energiaTexto);
            painel.add(energia);
        }
        return painel;
    }

    private JProgressBar criarBarra(int maximo, java.awt.Color cor) {
        JProgressBar barra = new JProgressBar(0, Math.max(1, maximo));
        barra.setStringPainted(true);
        barra.setForeground(cor);
        barra.setBackground(EstiloEldoria.FUNDO);
        barra.setBorderPainted(false);
        barra.setPreferredSize(new Dimension(320, 24));
        return barra;
    }

    private void atualizarInformacoes() {
        Personagem jogador = batalha.getJogador();
        vidaJogador.setValue(jogador.getVidaAtual());
        vidaJogador.setString(jogador.getVidaAtual() + " / " + jogador.getVidaMaxima());
        energiaJogador.setValue(jogador.getEnergiaAtual());
        energiaJogador.setString(jogador.getEnergiaAtual() + " / " + jogador.getEnergiaMaxima());
        vidaInimigo.setValue(batalha.getInimigo().getVidaAtual());
        vidaInimigo.setString(batalha.getInimigo().getVidaAtual() + " / " + batalha.getInimigo().getVidaMaxima());
        estado.setText(batalha.getEstadoAtual());
        pocoes.setText("Poções disponíveis: " + batalha.getQuantidadePocoes());
        boolean emAndamento = !batalha.isEncerrada();
        atacar.setEnabled(emAndamento);
        defender.setEnabled(emAndamento);
        especial.setEnabled(emAndamento && jogador.getEnergiaAtual() >= Batalha.CUSTO_HABILIDADE_ESPECIAL);
        pocao.setEnabled(emAndamento
                && batalha.getQuantidadePocoes() > 0
                && jogador.getVidaAtual() < jogador.getVidaMaxima());
    }

    private void executarAcao(Runnable acao) {
        try {
            acao.run();
            atualizarInformacoes();
        } catch (IllegalArgumentException | IllegalStateException erro) {
            JOptionPane.showMessageDialog(this, erro.getMessage(), "Ação não realizada", JOptionPane.WARNING_MESSAGE);
        }
    }
}
