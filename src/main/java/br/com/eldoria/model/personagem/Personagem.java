package br.com.eldoria.model.personagem;

import br.com.eldoria.model.Combatente;
import br.com.eldoria.patterns.strategy.EstrategiaAtaque;

public abstract class Personagem extends Combatente {
    private final String classe;
    private final int energiaMaxima;
    private final String habilidadeEspecial;
    private int energiaAtual;
    private EstrategiaAtaque estrategiaAtaque;

    protected Personagem(
            String nome,
            String classe,
            int vidaMaxima,
            int ataque,
            int defesa,
            int energiaMaxima,
            String habilidadeEspecial,
            EstrategiaAtaque estrategiaAtaque) {
        super(nome, vidaMaxima, ataque, defesa);
        if (classe == null || classe.isBlank()) {
            throw new IllegalArgumentException("A classe do personagem não pode ser vazia.");
        }
        if (energiaMaxima < 0) {
            throw new IllegalArgumentException("A energia máxima não pode ser negativa.");
        }
        if (habilidadeEspecial == null || habilidadeEspecial.isBlank()) {
            throw new IllegalArgumentException("A habilidade especial não pode ser vazia.");
        }
        if (estrategiaAtaque == null) {
            throw new IllegalArgumentException("A estratégia de ataque não pode ser nula.");
        }

        this.classe = classe;
        this.energiaMaxima = energiaMaxima;
        this.energiaAtual = energiaMaxima;
        this.habilidadeEspecial = habilidadeEspecial;
        this.estrategiaAtaque = estrategiaAtaque;
    }

    public String getClasse() {
        return classe;
    }

    public int getEnergiaMaxima() {
        return energiaMaxima;
    }

    public int getEnergiaAtual() {
        return energiaAtual;
    }

    public String getHabilidadeEspecial() {
        return habilidadeEspecial;
    }

    public EstrategiaAtaque getEstrategiaAtaque() {
        return estrategiaAtaque;
    }

    public void setEstrategiaAtaque(EstrategiaAtaque estrategiaAtaque) {
        if (estrategiaAtaque == null) {
            throw new IllegalArgumentException("A estratégia de ataque não pode ser nula.");
        }
        this.estrategiaAtaque = estrategiaAtaque;
    }

    public int calcularDano(Combatente alvo) {
        return estrategiaAtaque.calcularDano(this, alvo);
    }

    public boolean consumirEnergia(int quantidade) {
        if (quantidade < 0) {
            throw new IllegalArgumentException("A quantidade de energia não pode ser negativa.");
        }
        if (energiaAtual < quantidade) {
            return false;
        }
        energiaAtual -= quantidade;
        return true;
    }

    public void restaurarEnergia(int quantidade) {
        if (quantidade < 0) {
            throw new IllegalArgumentException("A quantidade de energia não pode ser negativa.");
        }
        energiaAtual = (int) Math.min(energiaMaxima, (long) energiaAtual + quantidade);
    }
}
