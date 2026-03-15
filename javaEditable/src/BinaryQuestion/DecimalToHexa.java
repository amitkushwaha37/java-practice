package BinaryQuestion;

import java.util.Scanner;

public class DecimalToHexa {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		
		String binary = "";
		
		while(n != 0) {
			int rem = n % 16;
			if(rem == 10) {
				binary = "a" + binary;
			}else if(rem == 11) {
				binary = "b" + binary;
			}else if(rem == 12) {
				binary = "c" + binary;
			}else if(rem == 13) {
				binary = "d" + binary;
			}else if(rem == 14) {
				binary = "e" + binary;
			}else if(rem == 15) {
				binary = "f" + binary;
			}else {
				binary = rem + binary;
			}
			
			n = n/16;
		}
		System.out.println(binary);
	/*	System.out.println(Integer.toBinaryString(n));
		System.out.println(Integer.toOctalString(n));
		System.out.println(Integer.toHexString(n));
	*/
	}
}


