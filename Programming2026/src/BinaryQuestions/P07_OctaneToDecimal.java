package BinaryQuestions;

public class P07_OctaneToDecimal {

	public static void main(String[] args) {
		
		int n = 14;
		int rem = 0;
		int k=1;
		
		while(n != 0) {
			int dig = n % 10;
			rem = rem +dig *k;;
			n = n/10;
			k = k * 8;
		}
		System.out.println(rem);

	}

}
