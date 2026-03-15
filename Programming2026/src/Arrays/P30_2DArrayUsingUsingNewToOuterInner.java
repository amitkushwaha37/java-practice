package Arrays;

import java.util.Scanner;

public class P30_2DArrayUsingUsingNewToOuterInner {

	public static void main(String[] args) {
	
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Outer");
		int outer=sc.nextInt();
		System.out.println("Enter Inner");
		int inner=sc.nextInt();
		
		int [][] a= new int[outer][inner];
		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a[i].length; j++) {
				System.out.println("Enter value for outer and inner");
				
				a[i][j]=sc.nextInt();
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
