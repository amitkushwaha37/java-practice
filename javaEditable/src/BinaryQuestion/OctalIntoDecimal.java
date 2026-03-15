package BinaryQuestion;

public class OctalIntoDecimal {

	public static void main(String[] args) {
		int n = 14;
		int sum = 0;
		int x = 1;
		
		while(n != 0) {
			int digit = n % 10;
			sum = sum + digit * x;
			n = n/10;
			x=x*8;
		}
		System.out.println(sum);
	}

}
