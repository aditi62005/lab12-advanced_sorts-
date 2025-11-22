import java.util.Arrays;
import java.util.Comparator;

public class AdvancedSorters {

    public static <K> void mergeSort(K[] S, Comparator<K> comp) {
        int n = S.length;
        if (n < 2) return;
        int m = n / 2;
        K[] a = Arrays.copyOfRange(S, 0, m);
        K[] b = Arrays.copyOfRange(S, m, n);
        mergeSort(a, comp);
        mergeSort(b, comp);
        merge(S, a, b, comp);
    }

    private static <K> void merge(K[] s, K[] a, K[] b, Comparator<K> comp) {
        int i = 0, j = 0, k = 0;
        int n1 = a.length, n2 = b.length;
        while (i < n1 && j < n2) {
            if (comp.compare(a[i], b[j]) <= 0) {
                s[k++] = a[i++];
            } else {
                s[k++] = b[j++];
            }
        }
        while (i < n1) s[k++] = a[i++];
        while (j < n2) s[k++] = b[j++];
    }

    public static <K> void quickSort(K[] S, Comparator<K> comp) {
        if (S.length < 2) return;
        quickSort(S, comp, 0, S.length - 1);
    }

    private static <K> void quickSort(K[] s, Comparator<K> comp, int a, int b) {
        if (a >= b) return;
        int p = partition(s, comp, a, b);
        quickSort(s, comp, a, p);
        quickSort(s, comp, p + 1, b);
    }

    private static <K> int partition(K[] s, Comparator<K> comp, int a, int b) {
        K x = s[a];
        int i = a - 1;
        int j = b + 1;
        while (true) {
            do { i++; } while (comp.compare(s[i], x) < 0);
            do { j--; } while (comp.compare(s[j], x) > 0);
            if (i >= j) return j;
            K t = s[i];
            s[i] = s[j];
            s[j] = t;
        }
    }
}
