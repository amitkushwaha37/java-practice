package Arrays;
// WAP take input from the user and store in the 
//array and find the sum of all the elements of array

import java.util.Scanner;

public class P03_SumOfElementsOfArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int sum = 0;
		
		int a[] = new int[n];
		
		for(int i = 0;i<a.length;i++) {
			a[i] = sc.nextInt();
		}
		
		for(int i = 0;i<a.length;i++) {
			sum = sum +a[i];
		}
		System.out.println(sum);
		
		sc.close();
	}

}
