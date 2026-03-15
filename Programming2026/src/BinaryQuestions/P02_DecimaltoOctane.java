package BinaryQuestions;

public class P02_DecimaltoOctane {

	public static void main(String[] args) {
		
		int n= 12;
		String rem = "";
		
		while( n != 0) {
			int dig = n % 8;
			rem = dig + rem;
			n = n/8;
		}
		System.out.println(rem);

	}

}
