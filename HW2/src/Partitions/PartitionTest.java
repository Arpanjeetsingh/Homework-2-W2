package Partitions;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class PartitionTest {

    @Test
    void testLomutoUnsorted() {
        int[] arr = {84, 3, 7, 1, 9, 6, 2, 5};

        int p = Partition.lomuto(arr, 0, arr.length - 1);
        assertTrue(p >= 0);

        int pivot = arr[p];

        for (int i = 0; i < p; i++) {
            assertTrue(arr[i] <= pivot);
        }

        for (int i = p + 1; i < arr.length; i++) {
            assertTrue(arr[i] >= pivot);
        }
    }

    @Test
    void testLomutoSorted() {
        int[] arr = {10, 17, 19, 21, 44, 55, 57, 63, 65, 67};
        int p = Partition.lomuto(arr, 0, arr.length - 1);
        assertTrue(p >= 0);
    }

    @Test
    void testLomutoEmpty() {
        int[] arr = {};
        assertEquals(-1, Partition.lomuto(arr, 0, 0));
    }

    @Test
    void testHoareUnsorted() {
        int[] arr = {84, 3, 7, 1, 9, 6, 2, 5};

        int p = Partition.hoare(arr, 0, arr.length - 1);
        assertTrue(p >= 0);

        int pivot = arr[p];

        for (int i = 0; i <= p; i++) {
            assertTrue(arr[i] <= pivot);
        }

        for (int i = p + 1; i < arr.length; i++) {
            assertTrue(arr[i] >= pivot);
        }
    }

    @Test
    void testHoareSorted() {
        int[] arr = {10, 17, 19, 21, 44, 55, 57, 63, 65, 67};
        int p = Partition.hoare(arr, 0, arr.length - 1);
        assertTrue(p >= 0);
    }

    @Test
    void testHoareEmpty() {
        int[] arr = {};
        assertEquals(-1, Partition.hoare(arr, 0, 0));
    }
}