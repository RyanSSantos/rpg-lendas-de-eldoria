package br.com.eldoria.model.batalha;

import br.com.eldoria.model.inimigo.Inimigo;
import br.com.eldoria.model.personagem.Personagem;
import br.com.eldoria.patterns.observer.EventoBatalha;
import br.com.eldoria.patterns.observer.ObservadorBatalha;
import br.com.eldoria.patterns.observer.ObservavelBatalha;
import br.com.eldoria.patterns.observer.TipoEventoBatalha;

import java.util.ArrayList;
import java.util.List;

public class Batalha implements ObservavelBatalha {
    public static final int CUSTO_HABILIDADE_ESPECIAL = 30;

    private final Personagem jogador;
    private final Inimigo inimigo;
    private final List<ObservadorBatalha> observadores = new ArrayList<>();
    private final List<EventoBatalha> eventosPendentes = new ArrayList<>();
    private EstadoBatalha estadoAtual;
    private boolean jogadorDefendendo;

    public Batalha(Personagem jogador, Inimigo inimigo) {
        if (jogador == null || inimigo == null) {
            throw new IllegalArgumentException("Jogador e inimigo são obrigatórios.");
        }
        if (!jogador.estaVivo() || !inimigo.estaVivo()) {
            throw new IllegalArgumentException("A batalha deve começar com ambos os combatentes vivos.");
        }

        this.jogador = jogador;
        this.inimigo = inimigo;
        this.estadoAtual = new EstadoAguardandoJogador();
    }

    public Personagem getJogador() {
        return jogador;
    }

    public Inimigo getInimigo() {
        return inimigo;
    }

    public String getEstadoAtual() {
        return estadoAtual.getNome();
    }

    public boolean isEncerrada() {
        return estadoAtual.estaFinalizado();
    }

    public boolean isVitoria() {
        return estadoAtual instanceof EstadoVitoria;
    }

    public boolean isDerrota() {
        return estadoAtual instanceof EstadoDerrota;
    }

    public boolean isTurnoJogador() {
        return estadoAtual instanceof EstadoAguardandoJogador;
    }

    public int atacar() {
        int dano = estadoAtual.atacar(this);
        notificarObservadores();
        return dano;
    }

    public void defender() {
        estadoAtual.defender(this);
        notificarObservadores();
    }

    public boolean usarHabilidadeEspecial() {
        boolean usada = estadoAtual.usarHabilidadeEspecial(this);
        notificarObservadores();
        return usada;
    }

    public int usarPocao(int recuperacao) {
        int vidaRecuperada = estadoAtual.usarPocao(this, recuperacao);
        notificarObservadores();
        return vidaRecuperada;
    }

    @Override
    public void adicionarObservador(ObservadorBatalha observador) {
        if (observador == null) {
            throw new IllegalArgumentException("O observador não pode ser nulo.");
        }
        if (!observadores.contains(observador)) {
            observadores.add(observador);
        }
    }

    @Override
    public void removerObservador(ObservadorBatalha observador) {
        if (observador == null) {
            throw new IllegalArgumentException("O observador não pode ser nulo.");
        }
        observadores.remove(observador);
    }

    int executarAtaqueJogador(boolean habilidadeEspecial) {
        int dano = jogador.calcularDano(inimigo);
        if (habilidadeEspecial) {
            dano *= 2;
        }
        inimigo.receberDano(dano);
        TipoEventoBatalha tipoAtaque = habilidadeEspecial
                ? TipoEventoBatalha.HABILIDADE_ESPECIAL
                : TipoEventoBatalha.ATAQUE_JOGADOR;
        String acao = habilidadeEspecial
                ? " usou " + jogador.getHabilidadeEspecial() + " contra "
                : " atacou ";
        registrarEvento(tipoAtaque, jogador.getNome() + acao + inimigo.getNome() + ", causando " + dano + " de dano.", dano);
        registrarEvento(TipoEventoBatalha.DANO_RECEBIDO,
                inimigo.getNome() + " recebeu " + dano + " de dano.", dano);
        return dano;
    }

    boolean consumirEnergiaHabilidadeEspecial() {
        boolean consumida = jogador.consumirEnergia(CUSTO_HABILIDADE_ESPECIAL);
        if (consumida) {
            registrarEvento(TipoEventoBatalha.ENERGIA_CONSUMIDA,
                    jogador.getNome() + " gastou " + CUSTO_HABILIDADE_ESPECIAL + " de energia.",
                    CUSTO_HABILIDADE_ESPECIAL);
        }
        return consumida;
    }

    void prepararDefesaJogador() {
        jogadorDefendendo = true;
        registrarEvento(TipoEventoBatalha.DEFESA_JOGADOR, jogador.getNome() + " está se defendendo.", 0);
    }

    void concluirAcaoJogador() {
        if (!inimigo.estaVivo()) {
            estadoAtual = new EstadoVitoria();
            registrarEvento(TipoEventoBatalha.VITORIA, jogador.getNome() + " venceu a batalha.", 0);
            return;
        }

        estadoAtual = new EstadoTurnoInimigo();
        registrarEvento(TipoEventoBatalha.TURNO_INIMIGO, "Turno de " + inimigo.getNome() + ".", 0);
        estadoAtual.executarTurnoInimigo(this);
    }

    int executarAtaqueInimigo() {
        int dano = Math.max(1, inimigo.getAtaque() - jogador.getDefesa());
        if (jogadorDefendendo) {
            dano = Math.max(1, dano / 2);
        }
        jogadorDefendendo = false;
        jogador.receberDano(dano);
        registrarEvento(TipoEventoBatalha.ATAQUE_INIMIGO,
                inimigo.getNome() + " atacou " + jogador.getNome() + ", causando " + dano + " de dano.", dano);
        registrarEvento(TipoEventoBatalha.DANO_RECEBIDO,
                jogador.getNome() + " recebeu " + dano + " de dano.", dano);
        return dano;
    }

    void concluirTurnoInimigo() {
        if (jogador.estaVivo()) {
            estadoAtual = new EstadoAguardandoJogador();
            registrarEvento(TipoEventoBatalha.TURNO_JOGADOR, "Turno de " + jogador.getNome() + ".", 0);
        } else {
            estadoAtual = new EstadoDerrota();
            registrarEvento(TipoEventoBatalha.DERROTA, jogador.getNome() + " foi derrotado.", 0);
        }
    }

    int recuperarVidaJogador(int quantidade) {
        if (!(estadoAtual instanceof EstadoAguardandoJogador)) {
            throw new IllegalStateException("A recuperação só pode ocorrer durante o turno do jogador.");
        }

        int vidaAntes = jogador.getVidaAtual();
        jogador.restaurarVida(quantidade);
        int vidaRecuperada = jogador.getVidaAtual() - vidaAntes;
        if (vidaRecuperada > 0) {
            registrarEvento(TipoEventoBatalha.RECUPERACAO,
                    jogador.getNome() + " recuperou " + vidaRecuperada + " pontos de vida.", vidaRecuperada);
        }
        return vidaRecuperada;
    }

    private void registrarEvento(TipoEventoBatalha tipo, String mensagem, int valor) {
        eventosPendentes.add(new EventoBatalha(tipo, mensagem, valor));
    }

    private void notificarObservadores() {
        List<EventoBatalha> eventos = List.copyOf(eventosPendentes);
        eventosPendentes.clear();
        List<ObservadorBatalha> observadoresAtuais = List.copyOf(observadores);
        for (EventoBatalha evento : eventos) {
            for (ObservadorBatalha observador : observadoresAtuais) {
                observador.aoOcorrerEvento(evento);
            }
        }
    }
}
