package Arrays;

import java.util.Scanner;

public class P31_2DArrayUsingNewWithJaggedArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the outer length");
		int outer = sc.nextInt();
		
		int a[][] = new int[outer][];
		
		for (int i = 0; i < a.length; i++) {
			System.out.println("enter the inner length");
			int inner = sc.nextInt();
			a[i] = new int[inner];
			for (int j = 0; j < a[i].length; j++) {
				System.out.println("enter the element");
				a[i][j] = sc.nextInt();
			}
		}
		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a[i].length; j++) {
				System.out.println(a[i][j] + " ");
			}
		}
	}
}
