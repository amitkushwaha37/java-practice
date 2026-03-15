package BinaryQuestion;

import java.util.Scanner;

public class Count1bitsInBinary {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		String binary = "";
		
		while(n != 0) {
			int rem = n % 2;
			binary = rem + binary;
			n = n/2;
		}
		int dec = Integer.valueOf(binary);
		System.out.println(decimalCount(dec));
		
	}
		public static int decimalCount(int n) {
			int count = 0;
			while(n != 0) {
				int digit = n % 10;
				if(digit ==1) {
					count++;
				}
				n = n/10;
			}
			return count;
		}

}
