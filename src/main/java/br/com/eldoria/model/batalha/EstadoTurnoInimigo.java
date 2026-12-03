package br.com.eldoria.model.batalha;

class EstadoTurnoInimigo implements EstadoBatalha {
    @Override
    public String getNome() {
        return "Turno do inimigo";
    }

    @Override
    public void executarTurnoInimigo(Batalha batalha) {
        batalha.executarAtaqueInimigo();
        batalha.concluirTurnoInimigo();
    }
}
