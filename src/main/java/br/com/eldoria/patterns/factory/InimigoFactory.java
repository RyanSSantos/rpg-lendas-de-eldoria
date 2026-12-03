package br.com.eldoria.patterns.factory;

import br.com.eldoria.model.inimigo.Dragao;
import br.com.eldoria.model.inimigo.Esqueleto;
import br.com.eldoria.model.inimigo.Goblin;
import br.com.eldoria.model.inimigo.Inimigo;
import br.com.eldoria.model.inimigo.Orc;

import java.util.Locale;

public class InimigoFactory {
    public Inimigo criarInimigo(String tipo) {
        if (tipo == null || tipo.isBlank()) {
            throw new IllegalArgumentException("O tipo de inimigo deve ser informado.");
        }

        return switch (tipo.trim().toLowerCase(Locale.ROOT)) {
            case "goblin" -> new Goblin();
            case "esqueleto" -> new Esqueleto();
            case "orc" -> new Orc();
            case "dragao", "dragão" -> new Dragao();
            default -> throw new IllegalArgumentException("Tipo de inimigo não reconhecido: " + tipo);
        };
    }
}
