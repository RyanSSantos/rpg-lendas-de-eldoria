package br.com.eldoria.patterns.observer;

public interface ObservavelBatalha {
    void adicionarObservador(ObservadorBatalha observador);

    void removerObservador(ObservadorBatalha observador);
}
