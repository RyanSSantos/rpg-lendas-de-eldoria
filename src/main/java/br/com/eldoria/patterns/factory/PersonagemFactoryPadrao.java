package br.com.eldoria.patterns.factory;

import br.com.eldoria.model.personagem.Arqueiro;
import br.com.eldoria.model.personagem.Guerreiro;
import br.com.eldoria.model.personagem.Mago;
import br.com.eldoria.model.personagem.Personagem;

public class PersonagemFactoryPadrao extends PersonagemFactory {
    @Override
    protected Personagem criarPersonagemPorTipo(String tipoNormalizado) {
        return switch (tipoNormalizado) {
            case "guerreiro" -> new Guerreiro();
            case "mago" -> new Mago();
            case "arqueiro" -> new Arqueiro();
            default -> throw new IllegalArgumentException(
                    "Tipo de personagem não reconhecido: " + tipoNormalizado);
        };
    }
}
