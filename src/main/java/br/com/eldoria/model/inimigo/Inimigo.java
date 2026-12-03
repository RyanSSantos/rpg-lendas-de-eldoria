package br.com.eldoria.model.inimigo;

import br.com.eldoria.model.Combatente;

public abstract class Inimigo extends Combatente {
    protected Inimigo(String nome, int vidaMaxima, int ataque, int defesa) {
        super(nome, vidaMaxima, ataque, defesa);
    }
}
