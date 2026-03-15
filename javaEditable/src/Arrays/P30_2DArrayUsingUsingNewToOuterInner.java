package Arrays;

import java.util.Scanner;

public class P30_2DArrayUsingUsingNewToOuterInner {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int outer = sc.nextInt();
		int inner = sc.nextInt();
		
		int[][] a = new int[outer][inner];

		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a[i].length; j++) {
				a[i][j] = sc.nextInt();
			}
		}
		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a[i].length; j++) {
			System.out.print(a[i][j] + " ");
			}
			System.out.println();
		}
	}

}
