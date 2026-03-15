package BinaryQuestion;

public class BinaryToOctal {

	public static void main(String[] args) {
		int n = decimal(11010);
		System.out.println("n"+n);
		String octal = "";
		
		while(n != 0) {
			int rem = n % 8;
			octal = rem + octal;
			System.out.println(octal + " value");
			n = n/8;
		}System.out.println(octal);
		
	}
	public static int decimal(int n) {
		int sum = 0;
		int x = 1;
		while(n != 0) {
			int digit = n % 10;
			sum = sum + digit * x;
			n = n/10;
			x = x * 2;
		}
		return sum;
	}

}
