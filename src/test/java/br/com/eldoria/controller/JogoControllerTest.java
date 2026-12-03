package br.com.eldoria.controller;

import br.com.eldoria.model.inimigo.Dragao;
import br.com.eldoria.model.inimigo.Esqueleto;
import br.com.eldoria.model.inimigo.Goblin;
import br.com.eldoria.model.inimigo.Orc;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class JogoControllerTest {
    @Test
    void exigeSelecaoEImpedeTrocaDePersonagemDuranteBatalha() {
        JogoController jogo = new JogoController();

        assertThrows(IllegalStateException.class, jogo::iniciarBatalha);
        assertThrows(IllegalStateException.class, jogo::avancarFase);
        jogo.selecionarPersonagem("guerreiro");
        jogo.iniciarBatalha();
        assertThrows(IllegalStateException.class, () -> jogo.selecionarPersonagem("mago"));
        assertThrows(IllegalStateException.class, jogo::iniciarBatalha);
    }

    @Test
    void partidaAvancaPelasTresFasesNormaisAteOBossEDaRecompensas() {
        JogoController jogo = new JogoController();
        jogo.selecionarPersonagem("mago");
        BatalhaController batalha = jogo.iniciarBatalha();

        assertEquals(1, batalha.getNumeroFase());
        assertInstanceOf(Goblin.class, batalha.getInimigo());
        assertEquals(3, batalha.getQuantidadePocoes());

        for (int fase = 1; fase <= JogoController.TOTAL_FASES; fase++) {
            vencerFase(batalha);
            if (fase < JogoController.TOTAL_FASES) {
                assertTrue(jogo.avancarFase());
                batalha = jogo.getBatalhaController();
                assertEquals(fase + 1, batalha.getNumeroFase());
                assertEquals(3 + fase, batalha.getQuantidadePocoes());
                assertTrue(batalha.getJogador().estaVivo());
                if (fase == 1) {
                    assertInstanceOf(Esqueleto.class, batalha.getInimigo());
                } else if (fase == 2) {
                    assertInstanceOf(Orc.class, batalha.getInimigo());
                } else {
                    assertInstanceOf(Dragao.class, batalha.getInimigo());
                }
            }
        }

        assertFalse(jogo.avancarFase());
        assertTrue(batalha.isVitoria());
        assertInstanceOf(Dragao.class, batalha.getInimigo());
    }

    @Test
    void recuperaVinteECincoPontosDeVidaEntreFases() {
        JogoController jogo = new JogoController();
        var personagem = jogo.selecionarPersonagem("guerreiro");
        personagem.receberDano(60);
        BatalhaController batalha = jogo.iniciarBatalha();

        batalha.atacar();
        batalha.atacar();
        int vidaAntesDaRecompensa = personagem.getVidaAtual();

        assertTrue(jogo.avancarFase());
        assertEquals(Math.min(personagem.getVidaMaxima(), vidaAntesDaRecompensa + 25),
                personagem.getVidaAtual());
    }

    private void vencerFase(BatalhaController batalha) {
        int turnos = 0;
        while (!batalha.isEncerrada() && turnos++ < 30) {
            int danoNormal = batalha.getJogador().calcularDano(batalha.getInimigo());
            if (batalha.getInimigo().getVidaAtual() <= danoNormal) {
                batalha.atacar();
            } else if (batalha.getJogador().getEnergiaAtual() >= 30) {
                batalha.usarHabilidadeEspecial();
            } else {
                batalha.atacar();
            }
        }
        assertTrue(batalha.isVitoria(), "A fase " + batalha.getNumeroFase() + " deveria terminar em vitória.");
    }
}
