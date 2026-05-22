import java.util.ArrayList;
import java.util.Comparator;

/**
 * SelectionSorter.java
 * Generic selection-sort implementation for ArrayList.
 * Does NOT use any sort method from the Java collections library.
 *
 * Algorithm:
 *   For each position i (0 .. n-2):
 *     1. Find the index of the minimum element in the unsorted portion [i .. n-1].
 *     2. Swap that element with the element at position i.
 */
public class SelectionSorter {

    /**
     * Sorts the given ArrayList in-place using the supplied Comparator.
     *
     * @param <T>        element type
     * @param list       the list to sort
     * @param comparator defines the ordering
     */
    public static <T> void sort(ArrayList<T> list, Comparator<T> comparator) {
        int n = list.size();

        for (int i = 0; i < n - 1; i++) {
            // Assume the current position holds the minimum
            int minIndex = i;

            // Scan the unsorted remainder for a smaller element
            for (int j = i + 1; j < n; j++) {
                if (comparator.compare(list.get(j), list.get(minIndex)) < 0) {
                    minIndex = j;
                }
            }

            // Swap only if a smaller element was found
            if (minIndex != i) {
                T temp = list.get(i);
                list.set(i, list.get(minIndex));
                list.set(minIndex, temp);
            }
        }
    }
}
