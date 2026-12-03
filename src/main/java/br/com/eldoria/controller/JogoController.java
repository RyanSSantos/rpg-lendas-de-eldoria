package br.com.eldoria.controller;

import br.com.eldoria.model.batalha.Batalha;
import br.com.eldoria.model.inimigo.Inimigo;
import br.com.eldoria.model.personagem.Personagem;
import br.com.eldoria.patterns.factory.InimigoFactory;

public class JogoController {
    private final PersonagemController personagemController;
    private final InimigoFactory inimigoFactory;
    private BatalhaController batalhaController;

    public JogoController() {
        this(new PersonagemController(), new InimigoFactory());
    }

    public JogoController(PersonagemController personagemController, InimigoFactory inimigoFactory) {
        if (personagemController == null || inimigoFactory == null) {
            throw new IllegalArgumentException("Os controllers e fábricas do jogo são obrigatórios.");
        }
        this.personagemController = personagemController;
        this.inimigoFactory = inimigoFactory;
    }

    public Personagem selecionarPersonagem(String tipo) {
        garantirBatalhaEncerrada();
        Personagem personagem = personagemController.selecionarPersonagem(tipo);
        batalhaController = null;
        return personagem;
    }

    public BatalhaController iniciarBatalha(String tipoInimigo) {
        garantirBatalhaEncerrada();
        Personagem personagem = personagemController.getPersonagemSelecionado();
        Inimigo inimigo = inimigoFactory.criarInimigo(tipoInimigo);
        batalhaController = new BatalhaController(new Batalha(personagem, inimigo));
        return batalhaController;
    }

    public Personagem getPersonagemSelecionado() {
        return personagemController.getPersonagemSelecionado();
    }

    public boolean temPersonagemSelecionado() {
        return personagemController.temPersonagemSelecionado();
    }

    public boolean temBatalha() {
        return batalhaController != null;
    }

    public BatalhaController getBatalhaController() {
        if (batalhaController == null) {
            throw new IllegalStateException("Nenhuma batalha foi iniciada.");
        }
        return batalhaController;
    }

    private void garantirBatalhaEncerrada() {
        if (batalhaController != null && !batalhaController.isEncerrada()) {
            throw new IllegalStateException("A batalha atual precisa terminar antes de iniciar outra.");
        }
    }
}
