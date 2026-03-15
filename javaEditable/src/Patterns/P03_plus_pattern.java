package Patterns;

public class P03_plus_pattern {

    public static void main(String[] args) {
        int n = 7;

        for (int i = 0; i < n; i++) {  // Loop for rows
            for (int j = 0; j < n; j++) {  // Loop for columns
                // Print '*' for middle row or middle column
                if (i == n / 2 || j == n / 2) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");  // Print space otherwise
                }
            }
            System.out.println();  // Move to the next line after each row
        }
    }
}
