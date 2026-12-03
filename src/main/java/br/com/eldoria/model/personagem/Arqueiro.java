package br.com.eldoria.model.personagem;

import br.com.eldoria.patterns.strategy.AtaqueArqueiro;

public class Arqueiro extends Personagem {
    public Arqueiro() {
        super("Arqueiro", "Arqueiro", 125, 24, 8, 90, "Flecha Precisa", new AtaqueArqueiro());
    }
}
