package br.com.eldoria.model.personagem;

import br.com.eldoria.patterns.strategy.AtaqueGuerreiro;

public class Guerreiro extends Personagem {
    public Guerreiro() {
        super("Guerreiro", "Guerreiro", 160, 22, 12, 60, "Golpe Poderoso", new AtaqueGuerreiro());
    }
}
