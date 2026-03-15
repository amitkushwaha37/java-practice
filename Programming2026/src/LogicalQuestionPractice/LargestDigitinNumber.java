package LogicalQuestionPractice;

public class LargestDigitinNumber {

	public static void main(String[] args) {
		
		int n=54533458;
		int large=0;
		while(n != 0) {
			int digit= n % 10;
			if(digit> large) {
				large=digit;
			}
			n=n/10;
		}
		System.out.println(large);

	}

}
