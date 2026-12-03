package br.com.eldoria.model;

public abstract class Combatente {
    private final String nome;
    private final int vidaMaxima;
    private final int ataque;
    private final int defesa;
    private int vidaAtual;

    protected Combatente(String nome, int vidaMaxima, int ataque, int defesa) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome do combatente não pode ser vazio.");
        }
        if (vidaMaxima <= 0) {
            throw new IllegalArgumentException("A vida máxima deve ser maior que zero.");
        }
        if (ataque < 0 || defesa < 0) {
            throw new IllegalArgumentException("Ataque e defesa não podem ser negativos.");
        }

        this.nome = nome;
        this.vidaMaxima = vidaMaxima;
        this.vidaAtual = vidaMaxima;
        this.ataque = ataque;
        this.defesa = defesa;
    }

    public String getNome() {
        return nome;
    }

    public int getVidaMaxima() {
        return vidaMaxima;
    }

    public int getVidaAtual() {
        return vidaAtual;
    }

    public int getAtaque() {
        return ataque;
    }

    public int getDefesa() {
        return defesa;
    }

    public boolean estaVivo() {
        return vidaAtual > 0;
    }

    public void receberDano(int dano) {
        if (dano < 0) {
            throw new IllegalArgumentException("O dano não pode ser negativo.");
        }
        vidaAtual = Math.max(0, vidaAtual - dano);
    }

    public void restaurarVida(int quantidade) {
        if (quantidade < 0) {
            throw new IllegalArgumentException("A quantidade de vida não pode ser negativa.");
        }
        vidaAtual = (int) Math.min(vidaMaxima, (long) vidaAtual + quantidade);
    }
}
