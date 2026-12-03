package br.com.eldoria.model.item;

public class Pocao {
    private final int recuperacaoVida;

    public Pocao(int recuperacaoVida) {
        if (recuperacaoVida <= 0) {
            throw new IllegalArgumentException("A recuperação da poção deve ser maior que zero.");
        }
        this.recuperacaoVida = recuperacaoVida;
    }

    public int getRecuperacaoVida() {
        return recuperacaoVida;
    }
}
