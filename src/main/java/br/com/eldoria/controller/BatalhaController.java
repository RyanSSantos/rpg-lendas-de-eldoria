package br.com.eldoria.controller;

import br.com.eldoria.model.batalha.Batalha;
import br.com.eldoria.model.inimigo.Inimigo;
import br.com.eldoria.model.personagem.Personagem;
import br.com.eldoria.patterns.observer.EventoBatalha;
import br.com.eldoria.patterns.observer.ObservadorBatalha;
import br.com.eldoria.patterns.observer.ObservavelBatalha;
import br.com.eldoria.patterns.observer.ObservadorHistoricoBatalha;

import java.util.List;

public class BatalhaController implements ObservavelBatalha {
    private final Batalha batalha;
    private final ObservadorHistoricoBatalha historico;

    public BatalhaController(Batalha batalha) {
        if (batalha == null) {
            throw new IllegalArgumentException("A batalha é obrigatória.");
        }
        this.batalha = batalha;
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

    @Override
    public void adicionarObservador(ObservadorBatalha observador) {
        batalha.adicionarObservador(observador);
    }

    @Override
    public void removerObservador(ObservadorBatalha observador) {
        batalha.removerObservador(observador);
    }
}
