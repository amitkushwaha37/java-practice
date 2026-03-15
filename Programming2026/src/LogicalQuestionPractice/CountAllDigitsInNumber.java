package LogicalQuestionPractice;

public class CountAllDigitsInNumber {

	public static void main(String[] args) {
		
		int n = 123455;
		int count=0;
		while(n != 0) {
			int digit= n % 10; //not need
			count++;
			n=n/10;
		}
		System.out.println(count);

	}

}
