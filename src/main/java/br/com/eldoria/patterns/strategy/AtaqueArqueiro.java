package br.com.eldoria.patterns.strategy;

import br.com.eldoria.model.Combatente;
import br.com.eldoria.model.personagem.Personagem;

public class AtaqueArqueiro implements EstrategiaAtaque {
    @Override
    public int calcularDano(Personagem atacante, Combatente alvo) {
        if (atacante == null || alvo == null) {
            throw new IllegalArgumentException("Atacante e alvo são obrigatórios.");
        }
        return Math.max(1, atacante.getAtaque() + 3 - alvo.getDefesa() / 2);
    }
}
