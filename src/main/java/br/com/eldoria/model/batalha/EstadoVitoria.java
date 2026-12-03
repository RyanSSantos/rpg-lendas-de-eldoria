package br.com.eldoria.model.batalha;

class EstadoVitoria implements EstadoBatalha {
    @Override
    public String getNome() {
        return "Vitória";
    }

    @Override
    public boolean estaFinalizado() {
        return true;
    }
}
