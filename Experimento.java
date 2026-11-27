import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Locale;
import java.util.Random;

public class Experimento {

    static final int[] TAMANHOS = {100, 1000, 5000, 10000, 50000};
    static final String[] TIPOS = {"aleatorio", "crescente", "decrescente"};
    static final int EXECUCOES = 5; // a primeira é descartada (warm-up)

    public static void main(String[] args) throws Exception {
        try (PrintWriter csv = new PrintWriter("resultados.csv")) {
            csv.println("algoritmo,tipo,n,tempo_medio_ms,comparacoes,movimentos");

            for (String tipo : TIPOS) {
                for (int n : TAMANHOS) {
                    int[] original = gerar(tipo, n);

                    // referência para validar o resultado
                    int[] referencia = original.clone();
                    Arrays.sort(referencia);

                    long somaTempo = 0;
                    long comparacoes = 0;
                    long movimentos = 0;

                    for (int r = 0; r < EXECUCOES; r++) {
                        int[] copia = original.clone();
                        InsertionSort alg = new InsertionSort();
                        alg.sort(copia);

                        if (!alg.isSorted(copia) || !Arrays.equals(copia, referencia)) {
                            throw new IllegalStateException(
                                "Resultado errado: tipo=" + tipo + ", n=" + n);
                        }

                        if (r > 0) { // descarta a primeira execução
                            somaTempo += alg.getExecutionTime();
                        }
                        comparacoes = alg.getComparisons();
                        movimentos = alg.getSwaps();
                    }

                    double mediaMs = somaTempo / (double) (EXECUCOES - 1) / 1_000_000.0;

                    csv.println(String.format(Locale.US, "InsertionSort,%s,%d,%.4f,%d,%d",
                            tipo, n, mediaMs, comparacoes, movimentos));
                    System.out.println(String.format(Locale.US,
                            "%s | n=%d | %.4f ms | comp=%d | mov=%d",
                            tipo, n, mediaMs, comparacoes, movimentos));
                }
            }
        }
        System.out.println("Pronto! Arquivo resultados.csv criado.");
    }

    static int[] gerar(String tipo, int n) {
        int[] v = new int[n];
        Random rnd = new Random(42); // semente fixa: mesmos dados em toda execução
        for (int i = 0; i < n; i++) {
            if (tipo.equals("aleatorio")) v[i] = rnd.nextInt(1_000_000);
            else if (tipo.equals("crescente")) v[i] = i;
            else v[i] = n - i; // decrescente
        }
        return v;
    }
}