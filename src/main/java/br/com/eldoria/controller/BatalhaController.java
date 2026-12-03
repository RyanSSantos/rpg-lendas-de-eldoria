package br.com.eldoria.controller;

import br.com.eldoria.model.batalha.Batalha;
import br.com.eldoria.model.inimigo.Inimigo;
import br.com.eldoria.model.item.Inventario;
import br.com.eldoria.model.item.Pocao;
import br.com.eldoria.model.personagem.Personagem;
import br.com.eldoria.patterns.observer.EventoBatalha;
import br.com.eldoria.patterns.observer.ObservadorBatalha;
import br.com.eldoria.patterns.observer.ObservavelBatalha;
import br.com.eldoria.patterns.observer.ObservadorHistoricoBatalha;

import java.util.List;

public class BatalhaController implements ObservavelBatalha {
    private final Batalha batalha;
    private final Inventario inventario;
    private final Pocao pocao;
    private final ObservadorHistoricoBatalha historico;
    private final int numeroFase;
    private final int totalFases;

    public BatalhaController(Batalha batalha) {
        this(batalha, new Inventario(3), new Pocao(40), 1, 4);
    }

    public BatalhaController(
            Batalha batalha,
            Inventario inventario,
            Pocao pocao,
            int numeroFase,
            int totalFases) {
        if (batalha == null) {
            throw new IllegalArgumentException("A batalha é obrigatória.");
        }
        if (inventario == null || pocao == null) {
            throw new IllegalArgumentException("O inventário e a poção são obrigatórios.");
        }
        if (totalFases <= 0 || numeroFase <= 0 || numeroFase > totalFases) {
            throw new IllegalArgumentException("A fase atual deve estar dentro do total de fases.");
        }
        this.batalha = batalha;
        this.inventario = inventario;
        this.pocao = pocao;
        this.numeroFase = numeroFase;
        this.totalFases = totalFases;
        this.historico = new ObservadorHistoricoBatalha();
        batalha.adicionarObservador(historico);
    }

    public Personagem getJogador() {
        return batalha.getJogador();
    }

    public Inimigo getInimigo() {
        return batalha.getInimigo();
    }

    public String getEstadoAtual() {
        return batalha.getEstadoAtual();
    }

    public boolean isEncerrada() {
        return batalha.isEncerrada();
    }

    public boolean isVitoria() {
        return batalha.isVitoria();
    }

    public boolean isDerrota() {
        return batalha.isDerrota();
    }

    public int getNumeroFase() {
        return numeroFase;
    }

    public int getTotalFases() {
        return totalFases;
    }

    public int getQuantidadePocoes() {
        return inventario.getQuantidadePocoes();
    }

    public List<EventoBatalha> getHistorico() {
        return historico.getEventos();
    }

    public int atacar() {
        return batalha.atacar();
    }

    public void defender() {
        batalha.defender();
    }

    public boolean usarHabilidadeEspecial() {
        return batalha.usarHabilidadeEspecial();
    }

    public boolean usarPocao() {
        if (!batalha.isTurnoJogador()) {
            throw new IllegalStateException("A poção só pode ser usada no turno do jogador.");
        }
        if (!inventario.temPocao() || getJogador().getVidaAtual() == getJogador().getVidaMaxima()) {
            return false;
        }
        if (!inventario.consumirPocao()) {
            return false;
        }
        return batalha.usarPocao(pocao.getRecuperacaoVida()) > 0;
    }

    @Override
    public void adicionarObservador(ObservadorBatalha observador) {
        batalha.adicionarObservador(observador);
    }

    @Override
    public void removerObservador(ObservadorBatalha observador) {
        batalha.removerObservador(observador);
    }
}
