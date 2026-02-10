package Partitions;

/**
 * Implements Lomuto and Hoare partition schemes
 */
public class Partition {

    /**
     * Lomuto partition scheme
     * @return pivot index after partition
     */
    public static int lomuto(int[] arr, int low, int high) {
        // Handle empty or null array
        if (arr == null || arr.length == 0) return -1;

        int pivot = arr[high];      // Choose last element as pivot
        int i = low - 1;            // Index for smaller elements

        // Move smaller elements to left side
        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                swap(arr, i, j);    // Swap smaller element forward
            }
        }

        swap(arr, i + 1, high);     // Place pivot correctly
        return i + 1;
    }

    /**
     * Hoare partition scheme
     * @return split index
     */
    public static int hoare(int[] arr, int low, int high) {
        // Handle empty or null array
        if (arr == null || arr.length == 0) return -1;

        int pivot = arr[low];       // Choose first element as pivot
        int i = low - 1;
        int j = high + 1;

        while (true) {
            // Move left pointer right
            do { i++; } while (arr[i] < pivot);

            // Move right pointer left
            do { j--; } while (arr[j] > pivot);

            // Stop when pointers cross
            if (i >= j) return j;

            swap(arr, i, j);        // Swap out-of-place elements
        }
    }

    /**
     * Swaps two elements in array
     */
    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}