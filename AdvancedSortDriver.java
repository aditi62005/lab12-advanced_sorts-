import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;

public class AdvancedSortDriver {
    public static void main(String[] args) {
        Comparator<Integer> comp = Comparator.naturalOrder();
        int n = 20;
        Random r = new Random();

        Integer[] a1 = new Integer[n];
        for (int i = 0; i < n; i++) {
            a1[i] = r.nextInt(100);
        }
        Integer[] a2 = Arrays.copyOf(a1, a1.length);

        System.out.println("--- Test: Random Array (n = 20) ---");
        System.out.println("Original:   " + Arrays.toString(a1));

        AdvancedSorters.mergeSort(a1, comp);
        System.out.println("Merge Sort: " + Arrays.toString(a1));

        System.out.println("Original:   " + Arrays.toString(a2));
        AdvancedSorters.quickSort(a2, comp);
        System.out.println("Quick Sort: " + Arrays.toString(a2));
    }
}
