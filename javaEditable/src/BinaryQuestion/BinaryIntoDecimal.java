 package BinaryQuestion;

public class BinaryIntoDecimal {

	public static void main(String[] args) {
		int n = 11001;
		int sum = 0;
		int x = 1;
		
		while(n != 0) {
			int digit = n % 10;
			System.out.println("digit:"+ digit);
			sum = sum + digit * x;
			System.out.println("sum:"+sum);
			n = n/10;
			System.out.println("n:"+n);
			x=x*2;
			System.out.println("x:"+x);
		}
		System.out.println("res:"+sum);
	}
}
