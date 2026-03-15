package BinaryQuestions;

public class P05_BinarytoOctane {

	public static void main(String[] args) {
		
		// binary to decimal
		
		int n = 11010;
		int sum = 0;
		int x=1;
		
		while(n != 0) {
		
			int dig= n % 10;
			sum = sum + dig * x;
			n=n/10;
			x=x*2;
		}
		System.out.println(sum);
		DecimalToOctane(sum);
	}

	public static void DecimalToOctane(int sum) {
		
		String oct="";
		
		while(sum != 0) {
			int dig = sum % 8;
			oct = dig + oct;
			sum = sum /8;
		}
		System.out.println(oct);
	}
}
