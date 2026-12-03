package br.com.eldoria.model.item;

public class Inventario {
    private int quantidadePocoes;

    public Inventario(int quantidadePocoes) {
        if (quantidadePocoes < 0) {
            throw new IllegalArgumentException("A quantidade inicial de poções não pode ser negativa.");
        }
        this.quantidadePocoes = quantidadePocoes;
    }

    public int getQuantidadePocoes() {
        return quantidadePocoes;
    }

    public boolean temPocao() {
        return quantidadePocoes > 0;
    }

    public boolean consumirPocao() {
        if (!temPocao()) {
            return false;
        }
        quantidadePocoes--;
        return true;
    }

    public void adicionarPocoes(int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade de poções adicionadas deve ser maior que zero.");
        }
        quantidadePocoes = Math.addExact(quantidadePocoes, quantidade);
    }
}
