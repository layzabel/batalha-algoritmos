# Batalha dos Algoritmos de Ordenação: Insertion Sort

Projeto Final de Projeto e Análise de Algoritmos.
Aluna: Layz Izabel Roriz Ardizzon 

## O que tem aqui

- `SortingAlgorithm.java`: interface padrão pedida no roteiro.
- `InsertionSort.java`: implementação do Insertion Sort (conta comparações, movimentos e tempo).
- `Main.java`: teste rápido com um vetor pequeno.
- `Experimento.java`: roda o experimento completo e gera o `resultados.csv`.
- `resultados.csv`: resultados dos testes (tempo médio, comparações e movimentos).

## Como executar

Requisito: JDK 21 instalado.

Pelo terminal, dentro da pasta do projeto:

```
javac *.java
java Main
java Experimento
```

- `java Main` ordena um vetor pequeno e mostra o resultado e os contadores.
- `java Experimento` testa os tamanhos 100, 1.000, 5.000, 10.000 e 50.000 com dados aleatórios, crescentes e decrescentes. O caso de 50.000 pode levar alguns segundos. No final cria o arquivo `resultados.csv`.

## Procedimento dos testes

Cada combinação roda 5 vezes, a primeira é descartada (aquecimento da JVM) e o tempo é a média das outras 4. Os dados aleatórios usam semente fixa (42). O resultado é validado com `isSorted` e comparado com `Arrays.sort()`.

## Regra de contagem

- Comparação: cada vez que a chave é comparada com um elemento da esquerda.
- Movimento: cada deslocamento para a direita mais a escrita final da chave.
