package br.com.eldoria.controller;

import br.com.eldoria.model.batalha.Batalha;
import br.com.eldoria.model.inimigo.Inimigo;
import br.com.eldoria.model.item.Inventario;
import br.com.eldoria.model.item.Pocao;
import br.com.eldoria.model.personagem.Personagem;
import br.com.eldoria.patterns.factory.InimigoFactory;
import br.com.eldoria.patterns.factory.InimigoFactoryPadrao;

import java.util.List;

public class JogoController {
    public static final int TOTAL_FASES = 4;
    private static final List<String> INIMIGOS_POR_FASE = List.of("goblin", "esqueleto", "orc", "dragao");
    private static final int POCOES_INICIAIS = 3;
    private static final int CURA_ENTRE_FASES = 25;
    private static final int ENERGIA_ENTRE_FASES = 60;

    private final PersonagemController personagemController;
    private final InimigoFactory inimigoFactory;
    private BatalhaController batalhaController;
    private Inventario inventario;
    private int faseAtual;

    public JogoController() {
        this(new PersonagemController(), new InimigoFactoryPadrao());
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
        inventario = null;
        faseAtual = 0;
        return personagem;
    }

    public BatalhaController iniciarBatalha() {
        garantirBatalhaEncerrada();
        if (faseAtual != 0) {
            throw new IllegalStateException("A partida atual já foi iniciada. Selecione um personagem para recomeçar.");
        }
        Personagem personagem = personagemController.getPersonagemSelecionado();
        inventario = new Inventario(POCOES_INICIAIS);
        faseAtual = 1;
        return criarBatalhaDaFase(personagem);
    }

    public boolean avancarFase() {
        if (batalhaController == null || !batalhaController.isVitoria()) {
            throw new IllegalStateException("Só é possível avançar após vencer a fase atual.");
        }
        if (faseAtual >= TOTAL_FASES) {
            return false;
        }

        Personagem personagem = personagemController.getPersonagemSelecionado();
        personagem.restaurarVida(Math.max(1, personagem.getVidaMaxima() / 4));
        personagem.restaurarEnergia(ENERGIA_ENTRE_FASES);
        inventario.adicionarPocoes(1);
        faseAtual++;
        criarBatalhaDaFase(personagem);
        return true;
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

    public int getFaseAtual() {
        return faseAtual;
    }

    public int getTotalFases() {
        return TOTAL_FASES;
    }

    public BatalhaController getBatalhaController() {
        if (batalhaController == null) {
            throw new IllegalStateException("Nenhuma batalha foi iniciada.");
        }
        return batalhaController;
    }

    private BatalhaController criarBatalhaDaFase(Personagem personagem) {
        String tipoInimigo = INIMIGOS_POR_FASE.get(faseAtual - 1);
        Inimigo inimigo = inimigoFactory.criarInimigo(tipoInimigo);
        batalhaController = new BatalhaController(
                new Batalha(personagem, inimigo),
                inventario,
                new Pocao(40),
                faseAtual,
                TOTAL_FASES);
        return batalhaController;
    }

    private void garantirBatalhaEncerrada() {
        if (batalhaController != null && !batalhaController.isEncerrada()) {
            throw new IllegalStateException("A batalha atual precisa terminar antes de iniciar outra.");
        }
    }
}
