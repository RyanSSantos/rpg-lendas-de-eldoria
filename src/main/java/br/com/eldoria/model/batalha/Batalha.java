package br.com.eldoria.model.batalha;

import br.com.eldoria.model.inimigo.Inimigo;
import br.com.eldoria.model.personagem.Personagem;

public class Batalha {
    public static final int CUSTO_HABILIDADE_ESPECIAL = 30;

    private final Personagem jogador;
    private final Inimigo inimigo;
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

    public int atacar() {
        return estadoAtual.atacar(this);
    }

    public void defender() {
        estadoAtual.defender(this);
    }

    public boolean usarHabilidadeEspecial() {
        return estadoAtual.usarHabilidadeEspecial(this);
    }

    int executarAtaqueJogador(boolean habilidadeEspecial) {
        int dano = jogador.calcularDano(inimigo);
        if (habilidadeEspecial) {
            dano *= 2;
        }
        inimigo.receberDano(dano);
        return dano;
    }

    boolean consumirEnergiaHabilidadeEspecial() {
        return jogador.consumirEnergia(CUSTO_HABILIDADE_ESPECIAL);
    }

    void prepararDefesaJogador() {
        jogadorDefendendo = true;
    }

    void concluirAcaoJogador() {
        if (!inimigo.estaVivo()) {
            estadoAtual = new EstadoVitoria();
            return;
        }

        estadoAtual = new EstadoTurnoInimigo();
        estadoAtual.executarTurnoInimigo(this);
    }

    int executarAtaqueInimigo() {
        int dano = Math.max(1, inimigo.getAtaque() - jogador.getDefesa());
        if (jogadorDefendendo) {
            dano = Math.max(1, dano / 2);
        }
        jogadorDefendendo = false;
        jogador.receberDano(dano);
        return dano;
    }

    void concluirTurnoInimigo() {
        estadoAtual = jogador.estaVivo() ? new EstadoAguardandoJogador() : new EstadoDerrota();
    }
}
