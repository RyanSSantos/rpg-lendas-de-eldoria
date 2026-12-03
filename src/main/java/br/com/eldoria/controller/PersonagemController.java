package br.com.eldoria.controller;

import br.com.eldoria.model.personagem.Personagem;
import br.com.eldoria.patterns.factory.PersonagemFactory;
import br.com.eldoria.patterns.factory.PersonagemFactoryPadrao;

public class PersonagemController {
    private final PersonagemFactory personagemFactory;
    private Personagem personagemSelecionado;

    public PersonagemController() {
        this(new PersonagemFactoryPadrao());
    }

    public PersonagemController(PersonagemFactory personagemFactory) {
        if (personagemFactory == null) {
            throw new IllegalArgumentException("A fábrica de personagens é obrigatória.");
        }
        this.personagemFactory = personagemFactory;
    }

    public Personagem selecionarPersonagem(String tipo) {
        personagemSelecionado = personagemFactory.criarPersonagem(tipo);
        return personagemSelecionado;
    }

    public boolean temPersonagemSelecionado() {
        return personagemSelecionado != null;
    }

    public Personagem getPersonagemSelecionado() {
        if (personagemSelecionado == null) {
            throw new IllegalStateException("Nenhum personagem foi selecionado.");
        }
        return personagemSelecionado;
    }

    public void limparSelecao() {
        personagemSelecionado = null;
    }
}
