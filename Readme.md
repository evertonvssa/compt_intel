# 🧬 Otimização por Algoritmo Genético em Java

Este repositório contém uma implementação educacional e robusta de um **Algoritmo Genético (AG)** em Java, estruturada seguindo as melhores práticas de organização de pastas. O código-fonte está localizado no diretório `src/`, dividido em duas classes principais: `src/algorithm/Gen.java` (o motor evolucionário, no pacote `algorithm`) e `src/Main.java` (o orquestrador do ciclo de vida das gerações).

O objetivo principal deste projeto é demonstrar de forma prática os conceitos de **Seleção Natural de Darwin**, aplicados à resolução de problemas de otimização numérica.

---

## 🎯 O Problema da Otimização

Para simular a evolução, definimos um problema simples, mas altamente ilustrativo: **encontrar o indivíduo "superpoderoso" cujos genes somem o maior valor possível.**

* **Cromossomo (Indivíduo):** Representado por uma lista (`List<Integer>`) com 10 genes (tamanho definido por `lenGene`).
* **Espaço de Busca de cada Gene:** Valores inteiros de `0` a `9`.
* **Solução Ótima (Indivíduo Perfeito):** `[9, 9, 9, 9, 9, 9, 9, 9, 9, 9]`
* **Aptidão Máxima (Fitness):** **90** (soma de todos os genes).

---

## 🔄 Fluxo de Execução do Algoritmo

O ciclo evolutivo implementado segue o padrão clássico de algoritmos evolucionários. A cada geração, a população atual sofre pressões seletivas e modificações genéticas para gerar a próxima geração.

```mermaid
graph TD
    A[Início: Gerar População Aleatória] --> B[Calcular Fitness da População]
    B --> C[Seleção por Torneio]
    C --> D[Cruzamento / Crossover]
    D --> E[Mutação dos Genes]
    E --> F{Critério de Parada Atingido?}
    F -- Não --> B
    F -- Sim --> G[Fim: Indivíduo Mais Apto Encontrado]
```

---

## 🛠️ Detalhes das Engrenagens

### 1. A Classe `Gen.java` (em `src/algorithm/Gen.java`)

A classe `Gen` gerencia o estado da população (`List<List<Integer>> individuos`) e encapsula toda a lógica matemática e os operadores genéticos.

#### Parâmetros de Configuração

Ao instanciar a classe, definimos as leis do ambiente biológico:

| Parâmetro | Tipo | Descrição |
| :--- | :--- | :--- |
| `tamanhoPop` | `int` | Quantidade total de indivíduos mantidos na população a cada geração. |
| `lenGene` | `int` | Tamanho do cromossomo (número de genes por indivíduo). |
| `taxaCruza` | `int` | Probabilidade percentual (0 a 100%) de ocorrer cruzamento entre pais selecionados. |
| `taxaMut` | `int` | Parâmetro regulador da taxa de mutação dos genes. |

#### Principais Métodos

* **`gerarPopulacao(Random rand)`**
  Cria uma população inicial contendo indivíduos preenchidos com genes aleatórios entre `0` e `9`.
* **`calcularFitness(List<Integer> individuo)`**
  Calcula o valor de aptidão (força de combate) do indivíduo. É a soma de todos os seus genes.
* **`selecaoTorneio(Random rand)`**
  Seleciona os indivíduos que farão parte da próxima geração. Para cada vaga da nova população:
  1. Sorteia aleatoriamente 3 indivíduos da população atual.
  2. Avalia a aptidão de cada um através de `calcularFitness`.
  3. O indivíduo com maior aptidão vence o torneio e é copiado para a nova população.
* **`cruzamento(Random rand)`**
  Agrupa os indivíduos em duplas e aplica o **Crossover de Ponto Único**:
  1. Um ponto de corte aleatório é escolhido ao longo do cromossomo.
  2. As partes finais dos cromossomos dos pais são trocadas, gerando dois filhos com características mistas.
  3. Este processo é governado pela probabilidade de `taxaCruza`.
* **`mutarLista(Random rand)`**
  Varre todos os indivíduos da população. Para cada gene de cada cromossomo, calcula a probabilidade de mutação. Se ativada, o gene é substituído por um novo número aleatório entre `0` e `9`. A mutação impede a convergência prematura ao introduzir nova diversidade genética no pool de dados.

---

### 2. A Classe `Main.java` (em `src/Main.java`)

A classe `Main` define o ponto de entrada da aplicação (`main`) e configura os parâmetros iniciais da evolução:

* **Tamanho da População:** 50 indivíduos
* **Tamanho do Cromossomo (lenGene):** 10
* **Taxa de Cruzamento:** 80%
* **Taxa de Mutação:** 5%
* **Número de Gerações:** 100

A cada iteração do loop de gerações, são executadas sequencialmente as etapas:
1. **`selecaoTorneio`** (Pressão seletiva elitista leve).
2. **`cruzamento`** (Recombinação de boas soluções).
3. **`mutarLista`** (Exploração de novas áreas do espaço de busca).
4. **Avaliação** (Identificação do melhor indivíduo e impressão dos resultados).

---

## 🚀 Como Executar o Projeto

Você pode compilar e executar o projeto diretamente no seu terminal. Certifique-se de possuir o Java Development Kit (JDK) instalado.

### 1. Compilação

Para manter o diretório do projeto limpo, os arquivos compilados são direcionados para a pasta `bin/`. A partir da raiz do projeto, execute:

```bash
javac -d bin src/Main.java src/algorithm/Gen.java
```

*(Nota: O compilador criará automaticamente o diretório `bin/` e organizará as classes compiladas seguindo a estrutura de pacotes).*

### 2. Execução

Rode o projeto informando a pasta `bin/` no Classpath (`-cp`):

```bash
java -cp bin Main
```

---

## 📊 Exemplo de Saída no Console

Durante a execução, o programa exibe o progresso evolutivo a cada 10 gerações, demonstrando como a aptidão dos líderes aumenta rapidamente nas primeiras iterações devido à seleção e ao crossover, refinando-se até atingir o patamar ótimo:

```text
====== INICIANDO ALGORITMO GENÉTICO ======
Problema Definido: Encontrar um individuo superpoderoso com a maior soma possível em seus genes.
Soma máxima possível = 90 (gene de tamanho 10, variando max até o número 9 cada espaço).
------------------------------------------
Geração 1	| Aptidão de Combate: 67	| Gene do Líder da Matilha: [9, 8, 3, 9, 7, 7, 7, 7, 7, 3]
Geração 10	| Aptidão de Combate: 82	| Gene do Líder da Matilha: [9, 8, 9, 8, 8, 9, 9, 8, 5, 9]
Geração 20	| Aptidão de Combate: 87	| Gene do Líder da Matilha: [9, 9, 9, 9, 9, 9, 9, 8, 7, 9]
Geração 30	| Aptidão de Combate: 89	| Gene do Líder da Matilha: [9, 9, 9, 9, 9, 9, 9, 9, 8, 9]
Geração 40	| Aptidão de Combate: 90	| Gene do Líder da Matilha: [9, 9, 9, 9, 9, 9, 9, 9, 9, 9]
Geração 50	| Aptidão de Combate: 90	| Gene do Líder da Matilha: [9, 9, 9, 9, 9, 9, 9, 9, 9, 9]
...
Geração 100	| Aptidão de Combate: 90	| Gene do Líder da Matilha: [9, 9, 9, 9, 9, 9, 9, 9, 9, 9]
====== FIM DA ERA ======
```

---

## 🧬 Conceitos Biológicos vs. Implementação Computacional

| Conceito Biológico | Implementação Computacional |
| :--- | :--- |
| **Indivíduo / Organismo** | Solução candidata (`List<Integer>`) |
| **Cromossomo** | O vetor de dados (`individuo`) |
| **Gene** | Um elemento específico da lista (um número inteiro) |
| **População** | Conjunto de soluções (`List<List<Integer>> individuos`) |
| **Aptidão (Fitness)** | Valor de retorno da função objetivo (`calcularFitness`) |
| **Seleção Natural** | Seleção por Torneio (`selecaoTorneio`) |
| **Reprodução / Crossover** | Troca de partes do vetor entre soluções (`cruzamento`) |
| **Mutação** | Alteração aleatória em um elemento específico (`mutarLista`) |
