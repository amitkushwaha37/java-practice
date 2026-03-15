package Arrays;

import java.util.Scanner;

public class P02_ArraysIntroduction {

    public static void main(String[] args) {
        // When you know the values
//        int[] a = {10, 20, 30, 40, 50};
//
//        System.out.println("Array with predefined values:");
//        for (int i = 0; i < a.length; i++) {
//            System.out.println(a[i]);
//        }

        // When you don't know the values
        Scanner sc = new Scanner(System.in);
        
        System.out.println("\nEnter the size of the array:");
        int n = sc.nextInt(); // Input for array size

        // Initialize the array with size n
        int[] b = new int[n];

        // Input values for the array
        for (int i = 0; i < b.length; i++) {
            System.out.println("Enter the value for index " + i + ":");
            b[i] = sc.nextInt(); // Store input values into the array
        }

        // Print the array values
        System.out.println("\nArray with user-defined values:");
        for (int i = 0; i < b.length; i++) {
            System.out.println(b[i]);
        }

        // Close the scanner to prevent resource leaks
        sc.close();
    }
}
