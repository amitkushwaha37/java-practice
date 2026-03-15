package InterviewQuestionQtalk;

import java.util.Scanner;

public class HarshadNumberOrNivenNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int sum = 0;
		int temp = n;
		while(n != 0) {
			int digit = n % 10;
			sum = sum + digit;	
			n = n/10;
			}
			if(temp % sum == 0) {
				System.out.println("its harshad number");
			}else {
				System.out.println("its not a harshad number");
		}
	}
}
