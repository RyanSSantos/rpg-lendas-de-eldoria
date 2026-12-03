package br.com.eldoria.patterns.factory;

import br.com.eldoria.model.inimigo.Inimigo;

import java.util.Locale;

public abstract class InimigoFactory {
    public final Inimigo criarInimigo(String tipo) {
        if (tipo == null || tipo.isBlank()) {
            throw new IllegalArgumentException("O tipo de inimigo deve ser informado.");
        }

        return criarInimigoPorTipo(tipo.trim().toLowerCase(Locale.ROOT));
    }

    protected abstract Inimigo criarInimigoPorTipo(String tipoNormalizado);
}
