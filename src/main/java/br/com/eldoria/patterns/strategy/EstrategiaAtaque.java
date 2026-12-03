package br.com.eldoria.patterns.strategy;

import br.com.eldoria.model.Combatente;
import br.com.eldoria.model.personagem.Personagem;

public interface EstrategiaAtaque {
    int calcularDano(Personagem atacante, Combatente alvo);
}
