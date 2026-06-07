package Revision_19122025.loop;

import java.util.*;

public class clock {

    public static void rotateRight(int[] arr, int k) {

        int n = arr.length;

        // Repeat k times
        for (int i = 0; i < k; i++) {

            // Step 1: store last element
            int last = arr[n - 1];

            // Step 2: shift all elements to right
            for (int j = n - 1; j > 0; j--) {
                arr[j] = arr[j - 1];
            }

            // Step 3: put last element at first
            arr[0] = last;
        }
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};
        int k = 1;

        rotateRight(arr, k);

        System.out.println(Arrays.toString(arr));
    }
}
