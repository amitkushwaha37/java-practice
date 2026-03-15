package Patterns;

public class P04_left_Right_Diagonal_pattern {
	public static void main(String[] args) {
		
		int n = 51;
		
		for (int i = 0; i < n; i++) { // outer loop
			for (int j = 0; j < n; j++) { // inner loop
				
				if (i == j || i + j == n - 1) {
					System.out.print("* ");
				}else {
					System.out.print("  ");
				}
			}
			System.out.println("");
		}
	}
}
	