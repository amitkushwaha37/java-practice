package BinaryQuestion;

import java.util.Scanner;

public class DecimalIntoBinary {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		
		String binary = "";
		
		while(n != 0) {
			int rem = n % 2;
			System.out.println("rem "+rem);
			binary = rem + binary;
			n = n/2;
			System.out.println("n"+ n);
		}
		System.out.println(binary +" binary");
	}
}
/* for exmaple 
 * 24/2 rem=0 , 
 * 12/2 rem=0, 
 * 6/2 rem=0, 
 * 3/2 rem=1, 
 * qustient=1.*/
