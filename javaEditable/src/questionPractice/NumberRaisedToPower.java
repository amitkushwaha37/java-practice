package questionPractice;
//find the result of number raised to the power

import java.util.Scanner;

public class NumberRaisedToPower {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt(); 
		int p = sc.nextInt();
		int pow = 1;
		
		for(int i = 1;i <=p;i++) {
			pow = pow * n;
		}
		System.out.println(pow);
		System.out.println(Math.pow(n, p));
	}

}
