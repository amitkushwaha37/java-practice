package questionPractice;
//check if the number is happy number or not.
//digits ke square ka sum = 1 then it is happy number.
//if digits ke square ka sum =4 then its is not a happy number.

public class HappyNumber {

	public static void main(String[] args) {
		int n = 19;
		
		while(n != 1 && n != 4) {
			n = sumOfSquare(n);
//			System.out.println("n = " + n);
		}
		if(n ==1) {
			System.out.println( "its a happy number");
		}else {
			System.out.println("its not a happy number");
		}
	}
	public static int sumOfSquare(int n) {
		int sum = 0;
		while(n != 0) {
			int digit = n % 10;
			sum = sum + (digit*digit);
			n=n/10;
		}
//		System.out.println("Sum = " + sum);
		return sum;
	}

}
