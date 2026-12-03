# Lendas de Eldoria

RPG de fantasia em Java Swing para um jogador, com batalhas por turnos, progressão em quatro fases e aplicação dos padrões Strategy, Factory Method, State e Observer.

## Requisitos

- JDK 21 ou superior.
- Apache Maven 3.9 ou superior.
- Ambiente com suporte gráfico para abrir a interface Swing.

O projeto usa Java 21, Maven e JUnit 5. Não utiliza frameworks de aplicação adicionais.

## Compilar, testar e executar

Na raiz do repositório:

```bash
mvn clean test
mvn package
java -cp target/classes br.com.eldoria.Main
```

O último comando inicia a interface gráfica. Em Windows, também pode ser executado no PowerShell:

```powershell
java -cp target\classes br.com.eldoria.Main
```

## Como jogar

1. Na tela inicial, escolha **Iniciar jogo**.
2. Selecione Guerreiro, Mago ou Arqueiro; os atributos são exibidos antes da confirmação.
3. Use **Atacar**, **Defender**, **Habilidade especial** ou **Usar poção** durante o turno.
4. Vença Goblin, Esqueleto e Orc para avançar até a batalha final contra o Dragão.

O jogador começa com três poções. Cada poção recupera até 40 pontos de vida e consome o turno; não pode ser usada com a vida cheia ou sem estoque. A habilidade especial custa 30 de energia. Entre as fases vencidas, o personagem recupera até 25 pontos de vida e 60 de energia, além de receber uma poção. A partida termina com a vitória sobre o Dragão ou com a derrota do personagem.

## Funcionalidades

- Telas inicial, seleção de personagem, batalha e resultado.
- Guerreiro, Mago e Arqueiro, cada qual com atributos e habilidade próprios.
- Goblin, Esqueleto, Orc e Dragão, com dificuldade crescente.
- Combate por turnos, defesa contra o próximo golpe, habilidades que consomem energia e poções limitadas.
- Barras de vida e energia, histórico de eventos e atualização da interface via Observer.
- Progressão automática após vencer cada fase normal e recompensa entre batalhas.

## Arquitetura e organização

O projeto separa responsabilidades em MVC:

- **Model** (`model/`): combatentes, personagens, inimigos, batalha, estados, inventário e poção; contém os dados e regras de domínio.
- **View** (`view/`): janela e telas Swing. `TelaBatalha` observa eventos e atualiza os componentes na Event Dispatch Thread.
- **Controller** (`controller/`): seleção do personagem, progressão e encaminhamento das ações da interface ao Model.
- **Patterns** (`patterns/`): Strategy, factories e Observer. Os estados da batalha ficam em `model/batalha/` junto ao contexto, mantendo internos os métodos de transição.

### Padrões de projeto

- **Strategy:** `Personagem` delega o cálculo de dano para `EstrategiaAtaque`; `AtaqueGuerreiro`, `AtaqueMago` e `AtaqueArqueiro` implementam comportamentos distintos e podem ser trocados.
- **Factory Method:** `PersonagemFactory` e `InimigoFactory` centralizam a criação dos produtos configurados a partir de identificadores conhecidos.
- **State:** `Batalha` delega ações e transições aos estados de espera do jogador, turno do inimigo, vitória e derrota. Estados finais bloqueiam ações.
- **Observer:** `Batalha` publica `EventoBatalha` por `ObservavelBatalha`. O histórico e a tela de batalha recebem eventos sem a View controlar as regras do combate.

## Testes

Os testes JUnit 5 ficam em `src/test/java/` e cobrem factories, estratégias, atributos, energia, inventário, poções, turnos, estados finais, notificações e progressão. Execute-os com `mvn test`.

## Documentação adicional

- [Resumo do desenvolvimento](docs/RESUMO_DESENVOLVIMENTO.md)
- [Diagrama de classes PlantUML](docs/diagrama-classes.puml)
