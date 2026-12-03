# Resumo do desenvolvimento — Lendas de Eldoria

## Tema e objetivo

Lendas de Eldoria é um RPG de fantasia para um jogador, desenvolvido como exercício de orientação a objetos e arquitetura de software. O jogador escolhe um herói e enfrenta quatro inimigos em batalhas por turnos. O objetivo é derrotar Goblin, Esqueleto e Orc, avançar com recompensas e vencer o Dragão, chefe final.

## Funcionalidades e organização

O projeto oferece telas Swing para início, seleção de personagem, batalha e resultado. Antes da escolha, a tela de seleção apresenta vida, ataque, defesa, energia e habilidade especial de Guerreiro, Mago e Arqueiro. Na batalha, o jogador pode atacar, defender, usar uma habilidade que custa energia ou consumir uma poção limitada. O inimigo responde automaticamente quando permanece vivo. Barras de vida e energia e um histórico mostram as alterações do combate.

O código segue MVC. O **Model** em `model/` concentra atributos e regras de personagens, inimigos, batalha, estados, inventário e poções. O **Controller** em `controller/` seleciona personagens, cria e encaminha ações de batalha e controla as fases. A **View** em `view/` exibe as telas e encaminha interações, sem calcular dano nem decidir regras do combate. A classe `Main` inicia a janela Swing na Event Dispatch Thread.

Há três fases normais e uma final: Goblin, Esqueleto, Orc e Dragão. Ao vencer uma fase normal, o jogo avança automaticamente, restaura até 25 pontos de vida e 60 de energia e concede uma poção. O jogador começa com três; cada uma restaura até 40 pontos de vida e consome o turno. A habilidade especial consome 30 de energia. Vitória ou derrota encerra a partida e apresenta a tela de resultado.

## Padrões de projeto

- **Strategy:** resolve a variação do cálculo de dano entre classes sem concentrar todos os comportamentos em `Personagem`. `Personagem` delega a `EstrategiaAtaque`; `AtaqueGuerreiro`, `AtaqueMago` e `AtaqueArqueiro` implementam as estratégias selecionadas por cada personagem.
- **Factory Method:** centraliza a criação configurada dos produtos e evita espalhar a instanciação pelas telas. `PersonagemFactory` cria personagens e `InimigoFactory` cria inimigos a partir de identificadores.
- **State:** mantém as regras dependentes do turno e do resultado fora de condicionais espalhadas. `Batalha` delega aos estados de espera do jogador, turno do inimigo, vitória e derrota; os estados finais impedem novas ações.
- **Observer:** desacopla as alterações do combate de quem as apresenta. `Batalha` emite eventos por `ObservavelBatalha`; `ObservadorHistoricoBatalha` registra as mensagens e `TelaBatalha` atualiza a interface.

## Decisões, testes e limitações

Uma decisão importante foi concluir a ação e a resposta automática do inimigo antes de publicar os eventos do turno. Assim, uma falha de um observador não interrompe o combate em um estado intermediário. As transições de estado também tornam explícito o bloqueio de ações depois de vitória ou derrota.

A suíte contém 18 testes JUnit 5 em `src/test/java/`, cobrindo factories, estratégias, limites de atributos, consumo de energia e poções, turnos, notificações, estados finais e a progressão até o chefe. Na validação deste ambiente, os 18 testes passaram usando o JUnit Platform disponível localmente. O Maven não estava instalado, portanto o ciclo `mvn test` não foi executado aqui; o projeto está configurado para executá-lo quando Maven estiver disponível.

O jogo é local e para um jogador: não há salvamento de partidas, áudio ou recursos de imagem. A interface foi verificada em modo headless por meio dos painéis e ações; a abertura visual da janela depende de um ambiente com desktop. Os valores de combate e a sequência de inimigos são fixos.
