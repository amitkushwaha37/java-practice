package BinaryQuestions;

public class P01_DecimalIntoBinary {

	public static void main(String[] args) {
		
		int n = 10;
		String rem =" ";
		
		while (n != 0) {
			int dig = n % 2;
			rem = dig + rem;
			n= n/2;
		}
		System.out.println(rem);
	}

}
