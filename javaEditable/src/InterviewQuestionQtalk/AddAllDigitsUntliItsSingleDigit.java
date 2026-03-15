package InterviewQuestionQtalk;

import java.util.Scanner;

public class AddAllDigitsUntliItsSingleDigit {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		/*int sum = 0;
		int add = 0;
		
		while(n != 0) {
			int digit = n % 10;//separating digits of given input
			sum = sum + digit;//adding the digits
			n = n/10;
		}
		if(sum >= 10) //i have to print if the digit is single integer
			{
			while(sum != 0) {
				int digit = sum % 10;//separating the digits again to find the single integer
				add = add + digit;
				sum = sum/10;
			}
			System.out.println(add);//printing the single integer
		}
		else {
			System.out.println(sum);
		}
		sc.close();
	}*/
	
		//Another way of doing this logic
	int sum = 0;
	
	while(n != 0 || sum > 9) {
		if(n == 0) {
			n = sum;
			sum =0;
		}
		int digit = n % 10;
		sum = sum + digit;
		n = n/10;
		}
		System.out.println(sum);
   }
}

	//another way of doin this 
//
//	int n = 4631;
//	if(n == 0) {
//		System.out.println(0);
//	}else if(n % 9 == 0) {
//		System.out.println(9);
//	}else {
//		System.out.println(n % 9);
//	}