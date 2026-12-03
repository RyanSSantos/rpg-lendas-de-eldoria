package br.com.eldoria.model.batalha;

import br.com.eldoria.controller.BatalhaController;
import br.com.eldoria.model.inimigo.Dragao;
import br.com.eldoria.model.inimigo.Goblin;
import br.com.eldoria.model.inimigo.Orc;
import br.com.eldoria.model.item.Inventario;
import br.com.eldoria.model.item.Pocao;
import br.com.eldoria.model.personagem.Guerreiro;
import br.com.eldoria.model.personagem.Mago;
import br.com.eldoria.patterns.observer.EventoBatalha;
import br.com.eldoria.patterns.observer.ObservadorHistoricoBatalha;
import br.com.eldoria.patterns.observer.TipoEventoBatalha;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BatalhaTest {
    @Test
    void ataqueExecutaTurnoDoInimigoEVoltaAoJogador() {
        Guerreiro jogador = new Guerreiro();
        Orc inimigo = new Orc();
        Batalha batalha = new Batalha(jogador, inimigo);

        assertEquals(19, batalha.atacar());
        assertEquals(86, inimigo.getVidaAtual());
        assertEquals(150, jogador.getVidaAtual());
        assertEquals("Aguardando jogador", batalha.getEstadoAtual());
    }

    @Test
    void defesaReduzSomenteODanoDoProximoAtaque() {
        Guerreiro jogador = new Guerreiro();
        Batalha batalha = new Batalha(jogador, new Dragao());

        batalha.defender();
        assertEquals(151, jogador.getVidaAtual());

        batalha.atacar();
        assertEquals(133, jogador.getVidaAtual());
    }

    @Test
    void habilidadeConsomeEnergiaECausaDanoDobrado() {
        Mago jogador = new Mago();
        Dragao inimigo = new Dragao();
        Batalha batalha = new Batalha(jogador, inimigo);

        assertTrue(batalha.usarHabilidadeEspecial());
        assertEquals(90, jogador.getEnergiaAtual());
        assertEquals(132, inimigo.getVidaAtual());
        assertEquals(75, jogador.getVidaAtual());
    }

    @Test
    void habilidadeSemEnergiaNaoCausaDanoNemAvancaOTurno() {
        Mago jogador = new Mago();
        jogador.consumirEnergia(jogador.getEnergiaAtual());
        Goblin inimigo = new Goblin();
        Batalha batalha = new Batalha(jogador, inimigo);

        assertFalse(batalha.usarHabilidadeEspecial());
        assertEquals(inimigo.getVidaMaxima(), inimigo.getVidaAtual());
        assertEquals(jogador.getVidaMaxima(), jogador.getVidaAtual());
        assertEquals("Aguardando jogador", batalha.getEstadoAtual());
    }

    @Test
    void pocaoRecuperaVidaConsomeInventarioEAvancaOTurno() {
        Guerreiro jogador = new Guerreiro();
        jogador.receberDano(60);
        Inventario inventario = new Inventario(2);
        BatalhaController controller = new BatalhaController(
                new Batalha(jogador, new Goblin()), inventario, new Pocao(40), 1, 4);

        assertTrue(controller.usarPocao());
        assertEquals(139, jogador.getVidaAtual());
        assertEquals(1, inventario.getQuantidadePocoes());
        assertTrue(controller.getHistorico().stream()
                .anyMatch(evento -> evento.tipo() == TipoEventoBatalha.RECUPERACAO && evento.valor() == 40));
    }

    @Test
    void pocaoNaoEConsumidaComVidaCheiaOuInventarioVazio() {
        Inventario inventario = new Inventario(1);
        BatalhaController vidaCheia = new BatalhaController(
                new Batalha(new Guerreiro(), new Goblin()), inventario, new Pocao(40), 1, 4);
        assertFalse(vidaCheia.usarPocao());
        assertEquals(1, inventario.getQuantidadePocoes());

        Guerreiro ferido = new Guerreiro();
        ferido.receberDano(20);
        BatalhaController semPocao = new BatalhaController(
                new Batalha(ferido, new Goblin()), new Inventario(0), new Pocao(40), 1, 4);
        assertFalse(semPocao.usarPocao());
        assertEquals(140, ferido.getVidaAtual());
        assertEquals("Aguardando jogador", semPocao.getEstadoAtual());
    }

    @Test
    void historicoRecebeEventosOrdenadosEObservadorRemovidoParaDeReceber() {
        Batalha batalha = new Batalha(new Guerreiro(), new Goblin());
        ObservadorHistoricoBatalha historico = new ObservadorHistoricoBatalha();
        List<EventoBatalha> eventosAdicionais = new ArrayList<>();
        batalha.adicionarObservador(historico);
        batalha.adicionarObservador(eventosAdicionais::add);

        batalha.atacar();

        List<EventoBatalha> eventos = historico.getEventos();
        assertEquals(6, eventos.size());
        assertEquals(TipoEventoBatalha.ATAQUE_JOGADOR, eventos.get(0).tipo());
        assertEquals(TipoEventoBatalha.TURNO_INIMIGO, eventos.get(2).tipo());
        assertEquals(TipoEventoBatalha.TURNO_JOGADOR, eventos.get(5).tipo());
        assertEquals(eventos.size(), eventosAdicionais.size());

        batalha.removerObservador(historico);
        batalha.atacar();
        assertEquals(6, historico.getEventos().size());
        assertTrue(eventosAdicionais.stream().anyMatch(evento -> evento.tipo() == TipoEventoBatalha.VITORIA));
    }

    @Test
    void vitoriaEDerrotaEncerramABatalhaEBloqueiamAcoes() {
        Batalha vitoria = new Batalha(new Guerreiro(), new Goblin());
        vitoria.atacar();
        vitoria.atacar();
        assertTrue(vitoria.isVitoria());
        assertTrue(vitoria.isEncerrada());
        assertThrows(IllegalStateException.class, vitoria::atacar);
        assertThrows(IllegalStateException.class, vitoria::defender);
        assertThrows(IllegalStateException.class, vitoria::usarHabilidadeEspecial);
        assertThrows(IllegalStateException.class, () -> vitoria.usarPocao(40));

        Batalha derrota = new Batalha(new Mago(), new Dragao());
        ObservadorHistoricoBatalha historicoDerrota = new ObservadorHistoricoBatalha();
        derrota.adicionarObservador(historicoDerrota);
        for (int turno = 0; turno < 4; turno++) {
            derrota.atacar();
        }
        assertTrue(derrota.isDerrota());
        assertTrue(derrota.isEncerrada());
        assertTrue(historicoDerrota.getEventos().stream()
                .anyMatch(evento -> evento.tipo() == TipoEventoBatalha.DERROTA));
        assertThrows(IllegalStateException.class, derrota::atacar);
        assertThrows(IllegalStateException.class, derrota::defender);
        assertThrows(IllegalStateException.class, derrota::usarHabilidadeEspecial);
        assertThrows(IllegalStateException.class, () -> derrota.usarPocao(40));
    }
}
