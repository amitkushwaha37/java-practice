package questionPractice;

import java.util.Scanner;

//find the sum of all the factor of the number

public class SumOfAllFactorOfNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int sum = 0;
		
		for(int i = 1; i <= n; i++) {
			if(n % i ==0) {
				sum = sum + i;
			}
		}
		System.out.println(sum);
	}
}
