package br.com.eldoria.patterns.observer;

import java.util.ArrayList;
import java.util.List;

public class ObservadorHistoricoBatalha implements ObservadorBatalha {
    private final List<EventoBatalha> eventos = new ArrayList<>();

    @Override
    public void aoOcorrerEvento(EventoBatalha evento) {
        if (evento == null) {
            throw new IllegalArgumentException("O evento é obrigatório.");
        }
        eventos.add(evento);
    }

    public List<EventoBatalha> getEventos() {
        return List.copyOf(eventos);
    }

    public void limpar() {
        eventos.clear();
    }
}
