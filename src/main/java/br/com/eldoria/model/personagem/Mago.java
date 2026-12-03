package br.com.eldoria.model.personagem;

import br.com.eldoria.patterns.strategy.AtaqueMago;

public class Mago extends Personagem {
    public Mago() {
        super("Mago", "Mago", 100, 30, 5, 120, "Bola de Fogo", new AtaqueMago());
    }
}
