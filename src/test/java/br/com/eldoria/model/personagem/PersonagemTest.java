package br.com.eldoria.model.personagem;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PersonagemTest {
    @Test
    void vidaPermaneceDentroDosLimitesAoReceberDanoERecuperar() {
        Guerreiro guerreiro = new Guerreiro();

        guerreiro.receberDano(999);
        assertEquals(0, guerreiro.getVidaAtual());
        assertFalse(guerreiro.estaVivo());

        guerreiro.restaurarVida(999);
        assertEquals(guerreiro.getVidaMaxima(), guerreiro.getVidaAtual());
        assertTrue(guerreiro.estaVivo());

        guerreiro.receberDano(1);
        guerreiro.restaurarVida(Integer.MAX_VALUE);
        assertEquals(guerreiro.getVidaMaxima(), guerreiro.getVidaAtual());
    }

    @Test
    void rejeitaDanoOuRecuperacaoNegativos() {
        Guerreiro guerreiro = new Guerreiro();

        assertThrows(IllegalArgumentException.class, () -> guerreiro.receberDano(-1));
        assertThrows(IllegalArgumentException.class, () -> guerreiro.restaurarVida(-1));
    }

    @Test
    void energiaSoEConsumidaQuandoHaSaldoERecuperacaoRespeitaOMaximo() {
        Guerreiro guerreiro = new Guerreiro();

        assertTrue(guerreiro.consumirEnergia(40));
        assertEquals(20, guerreiro.getEnergiaAtual());
        assertFalse(guerreiro.consumirEnergia(21));
        assertEquals(20, guerreiro.getEnergiaAtual());

        guerreiro.restaurarEnergia(999);
        assertEquals(guerreiro.getEnergiaMaxima(), guerreiro.getEnergiaAtual());
        guerreiro.consumirEnergia(1);
        guerreiro.restaurarEnergia(Integer.MAX_VALUE);
        assertEquals(guerreiro.getEnergiaMaxima(), guerreiro.getEnergiaAtual());
        assertThrows(IllegalArgumentException.class, () -> guerreiro.consumirEnergia(-1));
        assertThrows(IllegalArgumentException.class, () -> guerreiro.restaurarEnergia(-1));
    }
}
