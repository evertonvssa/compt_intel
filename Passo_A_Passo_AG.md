# 🧬 Entendendo o Algoritmo Genético em Java

Este documento explica, de forma clara e passo a passo, como o Algoritmo Genético (AG) foi estruturado e funciona através das suas duas classes: `Gen.java` (o motor da evolução) e `Main.java` (o executor de gerações).

---

## 🎯 Qual é a missão deste Algoritmo?
Para o computador saber o que otimizar, estipulamos que o objetivo final é **encontrar a lista de números cuja soma seja a maior possível**. 
Cada membro da população (um "indivíduo") possui um cromossomo formado por 10 valores na lista (genes), variando de 0 a 9. O ser vivo no estopim da evolução será o cromossomo `[9, 9, 9, 9, 9, 9, 9, 9, 9, 9]`, atingindo a pontuação perfeita de nota **90**.

---

## 1. As Engrenagens (`Gen.java`)

A classe `Gen` trabalha como as regras e a física da nossa simulação na natureza. Ela guarda a população em uma `List<List<Integer>> individuos` e é gerida por essas regras que você configurou na interface:

- **Tamanho da População (`tamanhoPop`)**: A quantidade limite de criaturas na sociedade.
- **Tamanho do Gene (`lenGene`)**: O tamanho da lista inteira que representa o indivíduo (o código genético).
- **Taxa de Mutação (`taxaMut`)**: Chance em porcentagem (%) dessa criatura sofrer uma mutação aleatória.
- **Taxa de Cruzamento (`taxaCruza`)**: Chance em porcentagem (%) de que dois seres escolhidos de fato acasalem e não apenas repliquem seus genes direto pros filhos.

### 🐣 A Criação (`gerarPopulacao`)
No começo, o algoritmo nasce leigo. O sistema invoca esse método para criar dezenas de indivíduos puramente com números sorteados e montando indivíduos como `[0, 5, 2, 7...]`.

### ⭐ A Função "Juiz" (`calcularFitness`)
Num problema real de IA as contas aqui podem ser enormes. Para o nosso problema o método é simples: **Qual é a força de combate (Fitness) daquele indivíduo?** Ele soma as posições. Uma lista com mais notas altas recebe a pontuação maior, classificando-o como "forte e adaptativo".

---

## 2. A Passagem das Eras (`Main.java`)

Na classe `Main`, criamos um laço (`for`) que rege a passagem de tempo em nossa simulação: **as Gerações**. A cada ciclo da geração, o relógio aplica 3 etapas fatais da teoria Darwinista antes da próxima geração assumir:

### Etapa 1: A Sobrevivência do Mais Forte (`selecaoTorneio`)
Nem todos passarão os seus genes para a frente. O algoritmo promove pequenos torneios: escolhe **3 membros ao acaso** do banco da população atual, lê suas notas usando o `calcularFitness()` e pega **apenas o vencedor**. Isso repete-se em dezenas de batalhas até reunirmos uma sala com "os novos pais", descartando com taxa altíssima os perdedores fracos e de código inútil.

### Etapa 2: A Cópia de Características (`cruzamento`)
Agora tendo a sala dos pais em mãos, eles são postos em casais (`get(0)` e `get(1)`). Baseado na sua `taxaCruza`, invocamos o **CrossOver (Cruzamento)** de ponto único: 
O computador corta um pedaço do código DNA de um pai e do outro pai, montando dois novos filhos que absorvem a métade superior e inferior de forma mista, para tentar ter a sorte de "puxar a melhor parte" dos pais.

Exemplo do corte de crossover:
- **Pai A**: `[1, 2, 3 | 4, 5]`   =>   **Filho 1**: `[1, 2, 3, 9, 9]`
- **Pai B**: `[9, 9, 9 | 9, 9]`   =>   **Filho 2**: `[9, 9, 9, 4, 5]`

### Etapa 3: Introduzindo Novidades (`mutarLista`)
A evolução estagna sem anomalias. Varremos todos os indivíduos gerados pela cruza para virarem a nova geração e batemos na probabilidade da `taxaMut`. Se a "roleta" acusar bingo, o gene num índice do sujeito é estuprado com um novo número aleatório do sistema. 
*Por que isso importa?* Se todo mundo na população virou `1, 1, 1...`, eles jamais crescerão. A mutação pode por acaso botar um `8` lá no meio. As próximas gerações verão que o `8` é forte, ele ganhará torneios e a mutação dominará o pool demográfico.

### 🏁 Fim de Geracão
Ao término da Etapa 3, a velha população morre de vez e é sobreescrita com a nova gerada. O `Main.java` roda o loop novamente para a Geração 2, 3, 4... até as características empurrarem inexoravelmente o "Filho de Ouro".
