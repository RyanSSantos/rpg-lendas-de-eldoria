package br.com.eldoria.patterns.factory;

import br.com.eldoria.model.personagem.Arqueiro;
import br.com.eldoria.model.personagem.Guerreiro;
import br.com.eldoria.model.personagem.Mago;
import br.com.eldoria.model.personagem.Personagem;

import java.util.Locale;

public class PersonagemFactory {
    public Personagem criarPersonagem(String tipo) {
        if (tipo == null || tipo.isBlank()) {
            throw new IllegalArgumentException("O tipo de personagem deve ser informado.");
        }

        return switch (tipo.trim().toLowerCase(Locale.ROOT)) {
            case "guerreiro" -> new Guerreiro();
            case "mago" -> new Mago();
            case "arqueiro" -> new Arqueiro();
            default -> throw new IllegalArgumentException("Tipo de personagem não reconhecido: " + tipo);
        };
    }
}
