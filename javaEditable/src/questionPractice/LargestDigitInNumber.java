package questionPractice;

import java.util.Scanner;

//find the largest digit in a number
public class LargestDigitInNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int large = 0;
		while(n != 0) {
			int digit= n % 10;
			if(digit > large) {
				large = digit;
			}
			n = n / 10;
		}
		System.out.println("largest number = "+large);
	}

}
