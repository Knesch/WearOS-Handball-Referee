# Árbitro de Andebol (Wear OS)

Este aplicativo é usado para contagem de gols e cronometragem em relógios Wear OS.

## Recursos (Wear OS App)

* **Tela inicial**: Início rápido via "Novo jogo" oder configuração de equipes.
* **Personalização de uniformes**: Cores de uniforme individuais para mandante e visitante.
* **Cronometragem precisa**: Iniciar e parar o tempo tocando na tela.
* **Máquina de estados e fases**:
    * **1º tempo**: Duração configurável (20, 25, 30 minutos ou personalizado).
    * **Intervalo**: Duração configurável (10 minutos, personalizado ou "Desligado" para transição direta para o 2º tempo).
    * **2º tempo**: Transição automática ou manual.
* **Modo de exibição do 2º tempo**: Configurável (0 a 30 min ou 30 a 60 min).
* **Aviso últimos 30 segundos**: Alerta de vibração distinto 30 segundos antes do fim do 2º tempo (ativável, padrão: Ligado).
* **Controle de gols**: Toque para adicionar gol (+1), toque longo para corrigir (-1).
* **Idiomas**: Suporta alemão, inglês, danés, sueco, norueguês, francês, espanhol, polonês, croata e português.

## Recursos (Companion App - Smartphone)

* **Gerenciamento de dispositivos**: Detecção automática de relógios Wear OS conectados.
* **Assistente de instalação**: Verifica se o aplicativo Wear OS está instalado no relógio e oferece um link direto para a Play Store.
* **Design moderno**: Utiliza layout edge-to-edge para uso ideal da tela.
* **Suporte ao modo escuro**: O aplicativo se adapta automaticamente às configurações do sistema do smartphone (Claro/Escuro).
* **Cor dinâmica**: Suporta Material You (Android 12+) para um esquema de cores harmonioso.

## Operação (Wear OS)

| Ação | Resultado |
|:---|:---|
| **Toque no tempo** | Iniciar / Parar relógio |
| **Botões de volume** | Iniciar / Parar relógio |
| **Toque longo no tempo** | Abrir ajuste de tempo |
| **Toque na metade** | Adicionar gol (+1) |
| **Toque longo na metade** | Subtrair gol (-1) |
| **Menu -> Próxima fase** | Mudar para intervalo / 2º tempo |
| **Menu -> Redefinir** | Limpar tudo |

## Testes unitários
```bash
./gradlew test
```
