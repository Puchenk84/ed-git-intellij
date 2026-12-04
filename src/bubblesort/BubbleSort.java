package bubblesort;

/** Ordena arrays de enteros con Bubble Sort. */
public class BubbleSort {

    public static void bubbleSort(int[] a) {
        int n = a.length - 1;

        for (int i = 0; i < n; i++) {
            for (int j = 1; j <= n - i; j++) {
                if (a[j - 1] > a[j]) {
                    swap(a, j - 1, j);
                }
            }
        }
    }

    /**
     * Ordena un array de números enteros de mayor a menor.
     *
     * @param a Array de enteros que se desea ordenar.
     */

    public static void bubbleSortDesc(int[] a) {
        int n = a.length - 1;

        for (int i = 0; i < n; i++) {
            for (int j = 1; j <= n - i; j++) {
                if (a[j - 1] < a[j]) {
                    swap(a, j - 1, j);
                }
            }
        }
    }

    private static void swap(int[] a, int i, int j) {
        int aux = a[i];
        a[i] = a[j];
        a[j] = aux;
    }
}