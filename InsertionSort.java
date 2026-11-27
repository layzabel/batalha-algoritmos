public class InsertionSort implements SortingAlgorithm {
    private long comparisons;
    private long swaps;
    private long executionTime;

    @Override
    public void sort(int[] array) {
        comparisons = 0;
        swaps = 0;
        long start = System.nanoTime();

        // Começa em 1: o elemento da posição 0 sozinho já está "ordenado".
        for (int i = 1; i < array.length; i++) {

            // A "carta" que vamos encaixar no lugar certo.
            int chave = array[i];

            // j começa no vizinho da esquerda e vai andando para trás.
            int j = i - 1;

            while (j >= 0) {
                comparisons++;                 // vamos comparar, então conta 1

                if (array[j] > chave) {        // o da esquerda é maior que a chave?
                    array[j + 1] = array[j];   // empurra ele 1 casa para a direita
                    swaps++;                   // contou 1 movimento
                    j--;                       // anda mais 1 casa para a esquerda
                } else {
                    break;                     // achou o lugar, para de andar
                }
            }

            // O lugar certo da chave é logo depois de j.
            array[j + 1] = chave;
            swaps++;                           // escrita final da chave também conta
        }

        executionTime = System.nanoTime() - start;
    }

    @Override
    public long getComparisons() { return comparisons; }

    @Override
    public long getSwaps() { return swaps; }

    @Override
    public long getExecutionTime() { return executionTime; }

    @Override
    public boolean isSorted(int[] array) {
        for (int i = 1; i < array.length; i++) {
            if (array[i - 1] > array[i]) return false;
        }
        return true;
    }
}