import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] array = {5, 2, 9, 1, 3};
        int[] copia = array.clone();

        InsertionSort algoritmo = new InsertionSort();
        algoritmo.sort(array);

        Arrays.sort(copia);

        System.out.println("Resultado: " + Arrays.toString(array));
        System.out.println("Ordenado? " + algoritmo.isSorted(array));
        System.out.println("Igual ao Arrays.sort? " + Arrays.equals(array, copia));
        System.out.println("Comparações: " + algoritmo.getComparisons());
        System.out.println("Trocas: " + algoritmo.getSwaps());
        System.out.println("Tempo (ns): " + algoritmo.getExecutionTime());
    }
}
