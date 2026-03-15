package questionPractice;

//Display all odd digits of given number

public class DisplayOddDigitsOfGivenNumber {

	public static void main(String[] args) {
		int n = 56329;
		while(n != 0) {
			int d = n % 10;
				if(d % 2 != 0) {
					System.out.println(d);
			}n = n/10;
		}	
	}

}
