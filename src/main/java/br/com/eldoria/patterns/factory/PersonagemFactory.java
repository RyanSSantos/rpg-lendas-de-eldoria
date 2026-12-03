package br.com.eldoria.patterns.factory;

import br.com.eldoria.model.personagem.Personagem;

import java.util.Locale;

public abstract class PersonagemFactory {
    public final Personagem criarPersonagem(String tipo) {
        if (tipo == null || tipo.isBlank()) {
            throw new IllegalArgumentException("O tipo de personagem deve ser informado.");
        }

        return criarPersonagemPorTipo(tipo.trim().toLowerCase(Locale.ROOT));
    }

    protected abstract Personagem criarPersonagemPorTipo(String tipoNormalizado);
}
