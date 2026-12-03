package br.com.eldoria.model.batalha;

class EstadoAguardandoJogador implements EstadoBatalha {
    @Override
    public String getNome() {
        return "Aguardando jogador";
    }

    @Override
    public int atacar(Batalha batalha) {
        int dano = batalha.executarAtaqueJogador(false);
        batalha.concluirAcaoJogador();
        return dano;
    }

    @Override
    public void defender(Batalha batalha) {
        batalha.prepararDefesaJogador();
        batalha.concluirAcaoJogador();
    }

    @Override
    public boolean usarHabilidadeEspecial(Batalha batalha) {
        if (!batalha.consumirEnergiaHabilidadeEspecial()) {
            return false;
        }

        batalha.executarAtaqueJogador(true);
        batalha.concluirAcaoJogador();
        return true;
    }

    @Override
    public int usarPocao(Batalha batalha, int recuperacao) {
        int vidaRecuperada = batalha.recuperarVidaJogador(recuperacao);
        if (vidaRecuperada > 0) {
            batalha.concluirAcaoJogador();
        }
        return vidaRecuperada;
    }
}
