package br.com.eldoria.model.batalha;

class EstadoDerrota implements EstadoBatalha {
    @Override
    public String getNome() {
        return "Derrota";
    }

    @Override
    public boolean estaFinalizado() {
        return true;
    }
}
