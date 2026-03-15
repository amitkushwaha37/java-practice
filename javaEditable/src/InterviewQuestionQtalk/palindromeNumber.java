package InterviewQuestionQtalk;

import java.util.Scanner;

public class palindromeNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int rev = 0;
		int temp = n;
		while(n != 0) {
			int digit = n % 10;
			rev = rev * 10 + digit;
			n=n/10;
		}
		if(temp == rev) {
			System.out.println("its is palindrome");
		}else {
			System.out.println("it is not palindrome");
		}
		
	}

}
