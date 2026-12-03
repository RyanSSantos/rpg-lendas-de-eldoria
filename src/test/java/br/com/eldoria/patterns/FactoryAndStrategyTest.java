package br.com.eldoria.patterns;

import br.com.eldoria.model.inimigo.Dragao;
import br.com.eldoria.model.inimigo.Esqueleto;
import br.com.eldoria.model.inimigo.Goblin;
import br.com.eldoria.model.inimigo.Orc;
import br.com.eldoria.model.personagem.Arqueiro;
import br.com.eldoria.model.personagem.Guerreiro;
import br.com.eldoria.model.personagem.Mago;
import br.com.eldoria.model.personagem.Personagem;
import br.com.eldoria.patterns.factory.InimigoFactory;
import br.com.eldoria.patterns.factory.InimigoFactoryPadrao;
import br.com.eldoria.patterns.factory.PersonagemFactory;
import br.com.eldoria.patterns.factory.PersonagemFactoryPadrao;
import br.com.eldoria.patterns.strategy.AtaqueMago;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FactoryAndStrategyTest {
    private final PersonagemFactory personagemFactory = new PersonagemFactoryPadrao();
    private final InimigoFactory inimigoFactory = new InimigoFactoryPadrao();

    @Test
    void factoriesCriamCadaTipoConhecido() {
        assertInstanceOf(Guerreiro.class, personagemFactory.criarPersonagem(" Guerreiro "));
        assertInstanceOf(Mago.class, personagemFactory.criarPersonagem("MAGO"));
        assertInstanceOf(Arqueiro.class, personagemFactory.criarPersonagem("arqueiro"));
        assertInstanceOf(Goblin.class, inimigoFactory.criarInimigo("goblin"));
        assertInstanceOf(Esqueleto.class, inimigoFactory.criarInimigo("ESQUELETO"));
        assertInstanceOf(Orc.class, inimigoFactory.criarInimigo("orc"));
        assertInstanceOf(Dragao.class, inimigoFactory.criarInimigo("dragao"));
        assertInstanceOf(Dragao.class, inimigoFactory.criarInimigo("dragão"));
    }

    @Test
    void factoriesRejeitamIdentificadoresVaziosOuDesconhecidos() {
        assertThrows(IllegalArgumentException.class, () -> personagemFactory.criarPersonagem(null));
        assertThrows(IllegalArgumentException.class, () -> personagemFactory.criarPersonagem("ladino"));
        assertThrows(IllegalArgumentException.class, () -> inimigoFactory.criarInimigo(" "));
        assertThrows(IllegalArgumentException.class, () -> inimigoFactory.criarInimigo("ciclope"));
    }

    @Test
    void metodoDeFabricaPermiteEspecializarCriacaoPorSubclasse() {
        PersonagemFactory fabricaEspecializada = new PersonagemFactory() {
            @Override
            protected Personagem criarPersonagemPorTipo(String tipoNormalizado) {
                assertEquals("mago", tipoNormalizado);
                return new Mago();
            }
        };

        assertInstanceOf(Mago.class, fabricaEspecializada.criarPersonagem(" MAGO "));
    }

    @Test
    void estrategiasCalculamDanoDeAcordoComAClasseEPodemSerTrocadas() {
        Guerreiro guerreiro = new Guerreiro();
        Mago mago = new Mago();
        Arqueiro arqueiro = new Arqueiro();
        Orc orc = new Orc();

        assertEquals(19, guerreiro.calcularDano(orc));
        assertEquals(26, mago.calcularDano(orc));
        assertEquals(23, arqueiro.calcularDano(orc));

        guerreiro.setEstrategiaAtaque(new AtaqueMago());
        assertEquals(18, guerreiro.calcularDano(orc));
    }
}
