package br.com.eldoria.patterns.factory;

import br.com.eldoria.model.inimigo.Dragao;
import br.com.eldoria.model.inimigo.Esqueleto;
import br.com.eldoria.model.inimigo.Goblin;
import br.com.eldoria.model.inimigo.Inimigo;
import br.com.eldoria.model.inimigo.Orc;

public class InimigoFactoryPadrao extends InimigoFactory {
    @Override
    protected Inimigo criarInimigoPorTipo(String tipoNormalizado) {
        return switch (tipoNormalizado) {
            case "goblin" -> new Goblin();
            case "esqueleto" -> new Esqueleto();
            case "orc" -> new Orc();
            case "dragao", "dragão" -> new Dragao();
            default -> throw new IllegalArgumentException("Tipo de inimigo não reconhecido: " + tipoNormalizado);
        };
    }
}
