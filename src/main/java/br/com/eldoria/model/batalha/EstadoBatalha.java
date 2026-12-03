package br.com.eldoria.model.batalha;

interface EstadoBatalha {
    String getNome();

    default boolean estaFinalizado() {
        return false;
    }

    default int atacar(Batalha batalha) {
        throw new IllegalStateException("Não é possível atacar no estado: " + getNome());
    }

    default void defender(Batalha batalha) {
        throw new IllegalStateException("Não é possível defender no estado: " + getNome());
    }

    default boolean usarHabilidadeEspecial(Batalha batalha) {
        throw new IllegalStateException("Não é possível usar habilidade no estado: " + getNome());
    }

    default int usarPocao(Batalha batalha, int recuperacao) {
        throw new IllegalStateException("Não é possível usar poção no estado: " + getNome());
    }

    default void executarTurnoInimigo(Batalha batalha) {
        throw new IllegalStateException("O turno do inimigo não pode ser executado no estado: " + getNome());
    }
}
